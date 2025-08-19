package X;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0e0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076170e0C {
    public final String LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<VideoItemParams> LIZJ;
    public final Function1<String, Unit> LIZLLL;
    public boolean LJ;
    public Boolean LJFF;

    public final void LIZIZ() {
        if (!Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
            return;
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ffObs][onMustUnBind] ");
        sb.append(LIZJ(null));
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        EventBusWrapper.unregister(this);
    }

    public final void LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Activity activityP;
        Intent intent;
        if (this.LJ) {
            return;
        }
        Boolean boolValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null && (intent = activityP.getIntent()) != null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
        }
        this.LJFF = boolValueOf;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ffObs][onMustBind] autoOpen:");
        sb.append(this.LJFF);
        sb.append(' ');
        sb.append(LIZJ(qModel));
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
            return;
        }
        EventBusWrapper.register(this);
    }

    public final String LIZJ(QModel qModel) {
        String strLIZ;
        VideoItemParams videoItemParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('_');
        if (qModel != null) {
            Aweme aweme = null;
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                aweme = videoItemParams.getAweme();
            }
            strLIZ = C0YYD.LIZ(aweme);
        } else if (this.LIZIZ.invoke().booleanValue()) {
            strLIZ = C0YYD.LIZ(this.LIZJ.invoke().getAweme());
        } else {
            strLIZ = "strNotBind";
        }
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }

    @Subscribe
    public final void onRenderFirstFrame(C1681590tkg event) {
        String aid;
        String aid2;
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZIZ.invoke().booleanValue()) {
            Aweme aweme = this.LIZJ.invoke().getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = event.LIZ;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(aid) && Intrinsics.areEqual(aid, aid2)) {
                if (!this.LJ) {
                    this.LJ = true;
                    final String strLIZJ = LIZJ(null);
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ffObs][onRenderFirstFrame] call aid:");
                    sb.append(aid2);
                    sb.append(' ');
                    sb.append(strLIZJ);
                    C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
                    Fragment fragment = this.LIZJ.invoke().fragment;
                    if (fragment != null && (view = fragment.getView()) != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e0D
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZLLL.invoke(strLIZJ);
                            }
                        });
                        return;
                    }
                    return;
                }
                String str2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[ffObs][onRenderFirstFrame] called aid:");
                sb2.append(aid2);
                sb2.append(' ');
                sb2.append(LIZJ(null));
                C1181120gjT.LIZ(str2, StringBuilderCache.release(sb2));
                return;
            }
            String str3 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ffObs][onRenderFirstFrame] diff aid. currentAid:");
            sb3.append(aid);
            sb3.append(" aid:");
            sb3.append(aid2);
            sb3.append(' ');
            sb3.append(LIZJ(null));
            C1181120gjT.LIZ(str3, StringBuilderCache.release(sb3));
            return;
        }
        String str4 = this.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[ffObs][onRenderFirstFrame] not bind ");
        sb4.append(LIZJ(null));
        C1181120gjT.LIZ(str4, StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1076170e0C(String tag, Function0<Boolean> isVideoItemParamInitialized, Function0<? extends VideoItemParams> videoItemParams, Function1<? super String, Unit> onFirstFrame) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(isVideoItemParamInitialized, "isVideoItemParamInitialized");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(onFirstFrame, "onFirstFrame");
        this.LIZ = tag;
        this.LIZIZ = isVideoItemParamInitialized;
        this.LIZJ = videoItemParams;
        this.LIZLLL = onFirstFrame;
    }
}
