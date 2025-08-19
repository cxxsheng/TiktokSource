package X;

import android.graphics.Bitmap;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.MusicDecorateTagStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FU9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FU9 {
    public static final C0FU9 LIZ = new C0FU9();

    public final void LIZ(MusicDecorateTagStruct musicDecorateTag, final Function1<? super Bitmap, Unit> callback) {
        UrlModel tagImageUrl;
        Intrinsics.checkNotNullParameter(musicDecorateTag, "musicDecorateTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!SettingsManager.getInstance().getBooleanValue("music_detail_name_tag_show_settings", true)) {
            return;
        }
        if (TiktokSkinHelper.isNightMode()) {
            tagImageUrl = musicDecorateTag.getDarkModeTagImageUrl();
        } else {
            tagImageUrl = musicDecorateTag.getTagImageUrl();
        }
        if (tagImageUrl == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(tagImageUrl));
        lightenImageRequestBuilderLoad.callerId("MusicDetailNickNameTag");
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08Z1
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null) {
                    callback.invoke(bitmap);
                }
            }
        });
    }

    public final void LIZIZ(int i, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("clip_tag_type", i);
        eventMapBuilderNewBuilder.appendParam("music_id", musicId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_detail_cliptag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.MusicDetailUtil", "com.ss.android.ugc.aweme.music.MusicDetailUtil", "logMusicDetailClipTagShow", "(ILjava/lang/String;)V", "0");
    }
}
