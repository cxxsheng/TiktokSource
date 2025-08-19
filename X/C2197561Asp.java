package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.luna.DirectlyGuideState;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Asp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197561Asp {
    public static SoftReference<GuideUseLunaDialogInfoResponse> LIZ;

    public static String LIZIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("guide_use_luna_dialog_v2_directly_guide", Integer.valueOf(DirectlyGuideState.DEFAULT.ordinal()))).intValue();
        if (iIntValue == DirectlyGuideState.DISABLE_AND_UNCHECKED.ordinal()) {
            return "cancel_no_ask_again";
        }
        if (iIntValue != DirectlyGuideState.DISABLE_AND_CHECKED.ordinal()) {
            DirectlyGuideState.ENABLE.ordinal();
            return "select_no_ask_again";
        }
        return "select_no_ask_again";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Axd, androidx.lifecycle.LifecycleObserver] */
    public static void LIZ(Context pageContext, final LifecycleRegistry dialogRegistry, final Lifecycle dialogLifecycle) {
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(dialogRegistry, "dialogRegistry");
        Intrinsics.checkNotNullParameter(dialogLifecycle, "dialogLifecycle");
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(pageContext);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != 0) {
            final ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.0Axd
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    dialogRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    dialogRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                }
            };
            lifecycle.addObserver(r1);
            dialogLifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Axe
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    dialogLifecycle.removeObserver(this);
                    lifecycle.removeObserver(r1);
                }
            });
        }
    }

    public static void LIZJ(String str, int i, int i2, String str2, String str3, Long l) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "response_error");
        eventMapBuilderNewBuilder.appendParam("collect_num", 0);
        eventMapBuilderNewBuilder.appendParam("comment_num", 0);
        eventMapBuilderNewBuilder.appendParam("lyric_error_code", 0);
        eventMapBuilderNewBuilder.appendParam("request_includes", i2);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("luna_song_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("media_type", str3);
        eventMapBuilderNewBuilder.appendParam("reco_song_infos_size", 0);
        eventMapBuilderNewBuilder.appendParam("style", i);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(l));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_use_luna_dialog_down_grade", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.luna.GuideUseDialogUtils", "com.ss.android.ugc.aweme.dsp.luna.GuideUseDialogUtils", "logGuideUseLunaDialogDownGrade", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/ss/android/ugc/aweme/apibean/SingleSongInfo;Ljava/util/List;Ljava/lang/Long;)V", "0");
    }
}
