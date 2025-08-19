package X;

import android.text.TextUtils;
import com.bytedance.bpea.core.BPEATransmit;
import com.ss.android.ugc.aweme.feed.helper.ReportNewUserBehavior;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAwemeModelsKt;

/* renamed from: X.19dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21628419dv extends C21621919cs {
    public boolean LIZLLL;

    public final void LJIILIIL(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel, String str) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_douyin_player_controller_first_video_play_finish_get_mob_distance_from_cache", "");
        try {
            LJIIL(aweme, iBaseListFragmentPanel, str);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x066d A[Catch: Exception -> 0x067f, TRY_LEAVE, TryCatch #0 {Exception -> 0x067f, blocks: (B:127:0x0371, B:129:0x0377, B:131:0x03f0, B:132:0x03f4, B:137:0x0470, B:141:0x0490, B:143:0x04b2, B:145:0x04b8, B:147:0x04be, B:148:0x04c2, B:150:0x04c8, B:152:0x04ce, B:153:0x04d2, B:155:0x04e0, B:157:0x04e8, B:158:0x04ee, B:160:0x04f8, B:162:0x0508, B:164:0x0518, B:165:0x051c, B:167:0x0526, B:172:0x0549, B:174:0x054d, B:176:0x0557, B:178:0x0569, B:179:0x057a, B:181:0x0588, B:182:0x0595, B:184:0x05c3, B:197:0x0614, B:199:0x061e, B:201:0x062c, B:203:0x0632, B:204:0x063a, B:206:0x0640, B:207:0x0650, B:209:0x0656, B:211:0x065c, B:213:0x066d, B:188:0x05d2, B:190:0x05d8, B:192:0x05e2, B:193:0x05e8, B:194:0x05fc, B:196:0x0602, B:169:0x0530, B:171:0x053e, B:138:0x0480, B:140:0x048b, B:133:0x0462), top: B:307:0x0371 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r22, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 2233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21628419dv.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, java.lang.String):void");
    }

    public static String LJIILJJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getCreativeIdStr() == null) {
            return "";
        }
        return awemeRawAdLIZIZ.getCreativeIdStr();
    }

    public final void LJIILL(Aweme aweme) {
        if (!TextUtils.isEmpty(this.LIZ.LIZ) && aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            ReportNewUserBehavior.LIZ(new C1987207jf(aweme.getAid(), 0, System.currentTimeMillis(), this.LIZ.LIZ));
        }
    }

    public C21628419dv(C19891112lO c19891112lO, IBaseListFragmentPanel iBaseListFragmentPanel) {
        super(c19891112lO, iBaseListFragmentPanel);
    }

    public static boolean LJIILLIIL(Aweme aweme, FeedLiveShareParams feedLiveShareParams) {
        boolean z;
        boolean z2 = !MemoriesAwemeModelsKt.isMemoriesFakeAweme(aweme);
        if (feedLiveShareParams != null && feedLiveShareParams.isFeedShareGuest()) {
            z = false;
        } else {
            z = true;
        }
        if (z2 && z) {
            return true;
        }
        return false;
    }
}
