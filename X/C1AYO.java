package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketSourceType;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenMode;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYO {
    public final RedPacketInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public long LJIJJLI;
    public int LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public Map<String, String> LJJIIJ;
    public boolean LJJIIJZLJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AYO)) {
            return false;
        }
        C1AYO c1ayo = (C1AYO) obj;
        return Intrinsics.areEqual(this.LIZ, c1ayo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ayo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ayo.LIZJ);
    }

    public final int hashCode() {
        RedPacketInfo redPacketInfo = this.LIZ;
        return ((((redPacketInfo == null ? 0 : redPacketInfo.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketOpenLogData(redPacketInfo=");
        sb.append(this.LIZ);
        sb.append(", orderNo=");
        sb.append(this.LIZIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AYO(RedPacketInfo redPacketInfo, String orderNo, String conversationId) {
        int redPacketType;
        String openMode;
        String value;
        String openMode2;
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        Long lValueOf;
        Integer numValueOf2;
        String str4;
        String str5;
        String title;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        String openCommand;
        String teaSource;
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = redPacketInfo;
        this.LIZIZ = orderNo;
        this.LIZJ = conversationId;
        this.LIZLLL = (redPacketInfo == null || (teaSource = redPacketInfo.getTeaSource()) == null) ? "" : teaSource;
        this.LJ = (redPacketInfo == null || (openCommand = redPacketInfo.getOpenCommand()) == null) ? "" : openCommand;
        C1AYX c1ayx = RedPacketType.Companion;
        if (redPacketInfo != null) {
            redPacketType = redPacketInfo.getRedPacketType();
        } else {
            redPacketType = -1;
        }
        c1ayx.getClass();
        this.LJFF = !C1AYX.LIZLLL(redPacketType);
        if (redPacketInfo != null) {
            openMode = redPacketInfo.getOpenMode();
        } else {
            openMode = null;
        }
        RedPacketOpenMode redPacketOpenMode = RedPacketOpenMode.WORD_COMMAND;
        if (!Intrinsics.areEqual(openMode, redPacketOpenMode.getValue()) && !Intrinsics.areEqual(openMode, RedPacketOpenMode.AUDIO_COMMAND.getValue())) {
            if (Intrinsics.areEqual(openMode, RedPacketOpenMode.PHOTO_COMMAND.getValue())) {
                value = RedPacketSourceType.SOURCE_PHOTO.getValue();
            } else {
                if (redPacketInfo != null) {
                    numValueOf3 = Integer.valueOf(redPacketInfo.getRedPacketType());
                } else {
                    numValueOf3 = null;
                }
                if (C1AYX.LJII(numValueOf3)) {
                    value = RedPacketSourceType.SOURCE_WISH.getValue();
                } else {
                    if (redPacketInfo != null) {
                        if (redPacketInfo.getRedPacketType() == RedPacketType.SINGLE_F2F_PITAYA.getValue()) {
                            value = RedPacketSourceType.SOURCE_PACE_TO_FACE.getValue();
                        } else {
                            numValueOf4 = Integer.valueOf(redPacketInfo.getRedPacketType());
                        }
                    } else {
                        numValueOf4 = null;
                    }
                    if (C1AYX.LIZ(numValueOf4)) {
                        value = RedPacketSourceType.SOURCE_EXCLUSIVE.getValue();
                    } else {
                        if (redPacketInfo != null) {
                            numValueOf5 = Integer.valueOf(redPacketInfo.getRedPacketType());
                        } else {
                            numValueOf5 = null;
                        }
                        if (C1AYX.LIZJ(numValueOf5)) {
                            value = RedPacketSourceType.SOURCE_MANGO_WISH.getValue();
                        } else {
                            value = RedPacketSourceType.SOURCE_NORMAL.getValue();
                        }
                    }
                }
            }
        } else {
            value = RedPacketSourceType.SOURCE_COMMAND.getValue();
        }
        this.LJI = value;
        if (redPacketInfo != null) {
            openMode2 = redPacketInfo.getOpenMode();
        } else {
            openMode2 = null;
        }
        this.LJIIIIZZ = DataTransferHelperKt.toIntSafely(openMode2);
        if (!C1AYX.LJFF(Integer.valueOf(redPacketInfo != null ? redPacketInfo.getRedPacketType() : -1))) {
            str = "";
        } else {
            str = "ug_activity";
        }
        this.LJIIIZ = str;
        if (redPacketInfo != null) {
            numValueOf = Integer.valueOf(redPacketInfo.getRedPacketType());
        } else {
            numValueOf = null;
        }
        boolean zLJII = C1AYX.LJII(numValueOf);
        String str6 = ProfileManager.VERSION;
        if (!zLJII) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        this.LJIIJ = str2;
        if (redPacketInfo == null || redPacketInfo.getCurUserRewardAmount() <= 0) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        this.LJIIJJI = str3;
        if (redPacketInfo != null) {
            lValueOf = Long.valueOf(redPacketInfo.getCurUserRewardAmount());
        } else {
            lValueOf = null;
        }
        this.LJIIL = String.valueOf(lValueOf);
        this.LJIILIIL = "0";
        this.LJIILJJIL = (redPacketInfo == null || (title = redPacketInfo.getTitle()) == null) ? "" : title;
        this.LJIILL = ConversationExtKt.LL(C1723450uqC.LIZ().LJII(conversationId)) ? str6 : "0";
        if (redPacketInfo != null) {
            numValueOf2 = Integer.valueOf(redPacketInfo.getRedPacketType());
        } else {
            numValueOf2 = null;
        }
        if (C1AYX.LJI(numValueOf2)) {
            str4 = "视频红包";
        } else {
            str4 = "私信红包";
        }
        this.LJIILLIIL = str4;
        this.LJIJJLI = redPacketInfo != null ? redPacketInfo.getAmount() : 0L;
        String openMode3 = redPacketInfo != null ? redPacketInfo.getOpenMode() : null;
        if (Intrinsics.areEqual(openMode3, RedPacketOpenMode.NORMAL.getValue())) {
            str5 = "开";
        } else if (Intrinsics.areEqual(openMode3, redPacketOpenMode.getValue())) {
            str5 = "令";
        } else if (Intrinsics.areEqual(openMode3, RedPacketOpenMode.AUDIO_COMMAND.getValue())) {
            str5 = "语音";
        } else if (!Intrinsics.areEqual(openMode3, RedPacketOpenMode.PHOTO_COMMAND.getValue())) {
            str5 = "";
        } else {
            str5 = "相机";
        }
        this.LJJ = str5;
        this.LJJI = orderNo;
        this.LJJIFFI = "";
        this.LJJII = "";
        this.LJJIII = "";
    }
}
