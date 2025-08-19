package X;

import android.content.Context;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830670xd8 {
    public static Map<String, ? extends AbstractC1830530xcu> LIZ;
    public static final Map<String, ? extends AbstractC1830570xcy> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("android_aweme_history", new AbstractC1830570xcy() { // from class: X.0xdA
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "android_aweme_history";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "历史观看";
        }
    }), TuplesKt.to("android_rapid_position", new AbstractC1830570xcy() { // from class: X.0xd6
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "android_rapid_position";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "快速定位";
        }

        @Override // X.AbstractC1830530xcu
        public final boolean LIZLLL() {
            return super.LIZLLL();
        }
    }), TuplesKt.to("android_music_dislike", new AbstractC1830570xcy() { // from class: X.0xdB
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "android_music_dislike";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "屏蔽不喜欢的音乐";
        }
    }), TuplesKt.to("android_aweme_shake", new AbstractC1830570xcy() { // from class: X.0xdD
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "android_aweme_shake";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "抖音抖起来";
        }
    }), TuplesKt.to("android_aweme_resume_play", new AbstractC1830570xcy() { // from class: X.0xdC
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "android_aweme_resume_play";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "视频历史播放进度恢复";
        }
    }), TuplesKt.to("vision_search", new AbstractC1830570xcy() { // from class: X.0xd9
        @Override // X.AbstractC1830530xcu
        public final String LIZ() {
            return "vision_search";
        }

        @Override // X.AbstractC1830530xcu
        public final String LIZIZ() {
            return "视觉搜索";
        }

        @Override // X.AbstractC1830530xcu
        public final boolean LIZLLL() {
            return true;
        }

        @Override // X.AbstractC1830570xcy, X.AbstractC1830530xcu
        public final void LJ(Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LJ(context, z);
            EventBusWrapper.post(new Object() { // from class: X.0xdJ
            });
        }
    }));
    public static final Map<String, ? extends AbstractC1830560xcx> LIZJ = MapsKt__MapsKt.emptyMap();
}
