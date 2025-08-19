package com.bytedance.android.livesdk.gift.platform.business.normal.model;

import X.C0ADR;
import X.C0ADV;
import X.C1637970scK;
import X.C1638080scV;
import X.C1638520sdD;
import X.C1638530sdE;
import X.C1638570sdI;
import X.C1638610sdM;
import X.C1638650sdQ;
import X.C1644670sn8;
import X.C671250QEm;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638630sdO;
import X.InterfaceC1642820sk9;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftIMPriority;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes27.dex */
public class NormalGiftMessage implements C0ADV, Comparable<NormalGiftMessage>, InterfaceC1642820sk9 {
    public SendTogetherInfo D;
    public ExtraEffectInfo E;
    public List<SeriesPlayGiftData> F;
    public long G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6517J;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public String f6518O;
    public final long a;
    public final long b;
    public String c;
    public IText d;
    public IBaseUser e;
    public IBaseUser f;
    public long h;
    public boolean i;

    /* renamed from: m, reason: collision with root package name */
    public long f6519m;
    public IImageModel o;
    public boolean p;
    public String q;
    public String r;
    public Map<String, Long> s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1638630sdO f6520t;
    public IGiftIMPriority u;
    public boolean v;
    public ILiteGiftProtocol w;
    public C1637970scK z;
    public int g = 1;
    public Map<Integer, Long> j = new HashMap();
    public long k = 1;
    public long l = 0;
    public int n = 0;
    public long x = 0;
    public int y = 0;
    public Map<Long, C1637970scK> A = new LinkedHashMap();
    public int B = -1;
    public List<String> C = new ArrayList();
    public boolean K = false;
    public long L = 0;
    public boolean M = false;

    /* loaded from: classes4.dex */
    public enum GiftType {
        normal,
        group
    }

    public final int hashCode() {
        return 0;
    }

    @Override // X.InterfaceC1642820sk9
    public final String LIZIZ() {
        return this.q;
    }

    @Override // X.InterfaceC1642820sk9
    public final boolean LIZJ() {
        return this.p;
    }

    @Override // X.InterfaceC1642820sk9
    public final long LIZLLL() {
        return this.f6519m;
    }

    @Override // X.InterfaceC1642820sk9
    public final String LJ() {
        return this.r;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getDescription() {
        return this.c;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final long getGiftId() {
        return this.b;
    }

    @Override // X.InterfaceC1642820sk9
    public final long getGroupCount() {
        return this.k;
    }

    @Override // X.InterfaceC1642820sk9
    public final long getGroupId() {
        return this.l;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final long getMsgId() {
        return this.a;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final IBaseUser getToUser() {
        return this.f;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final boolean isLocal() {
        return this.v;
    }

    public long getTotalMoney() {
        return LJIJ(false);
    }

    public final IAssetEffectUtilMessage LJIIL() {
        InterfaceC1638630sdO interfaceC1638630sdO = this.f6520t;
        if (interfaceC1638630sdO instanceof IAssetEffectUtilMessage) {
            return (IAssetEffectUtilMessage) interfaceC1638630sdO;
        }
        return null;
    }

    public final IAssetMessage LJIILIIL() {
        InterfaceC1638630sdO interfaceC1638630sdO = this.f6520t;
        if (interfaceC1638630sdO instanceof IAssetMessage) {
            return (IAssetMessage) interfaceC1638630sdO;
        }
        return null;
    }

    public final IGiftMessage LJIILLIIL() {
        InterfaceC1638630sdO interfaceC1638630sdO = this.f6520t;
        if (interfaceC1638630sdO instanceof IGiftMessage) {
            return (IGiftMessage) interfaceC1638630sdO;
        }
        return null;
    }

    public final ILightGiftMessage LJIIZILJ() {
        InterfaceC1638630sdO interfaceC1638630sdO = this.f6520t;
        if (interfaceC1638630sdO instanceof ILightGiftMessage) {
            return (ILightGiftMessage) interfaceC1638630sdO;
        }
        return null;
    }

    @Override // X.InterfaceC1642820sk9
    public final String getFromUserId() {
        IBaseUser iBaseUser = this.e;
        if (iBaseUser != null) {
            return String.valueOf(iBaseUser.getIdString());
        }
        return "";
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getLogId() {
        InterfaceC1638630sdO interfaceC1638630sdO = this.f6520t;
        if (interfaceC1638630sdO == null) {
            return "";
        }
        return interfaceC1638630sdO.getLogId();
    }

    public final long getTotalCount() {
        return (this.f6519m + this.n) * this.k;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getTraceId() {
        if (LJIILLIIL() != null) {
            return LJIILLIIL().getTraceId();
        }
        return null;
    }

    public final void LJFF() {
        if (C1644670sn8.LIZIZ() != null && !this.v) {
            LJIL(this.f6519m + this.n);
            this.n = 0;
        } else {
            this.f6519m++;
            this.n--;
        }
    }

    public final Boolean LJIIIZ() {
        IGiftMessage iGiftMessageLJIILLIIL = LJIILLIIL();
        if (iGiftMessageLJIILLIIL == null) {
            return Boolean.FALSE;
        }
        GiftTrayInfo trayInfo = iGiftMessageLJIILLIIL.getTrayInfo();
        if (trayInfo == null) {
            return Boolean.FALSE;
        }
        TrayPostEffect trayPostEffect = trayInfo.getTrayPostEffect();
        if (trayPostEffect == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(C0ADR.LIZ(trayPostEffect));
    }

    public final String LJIIJJI() {
        if (this.x == 0) {
            this.x = LJIILJJIL().longValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(0L);
        sb.append(String.valueOf(this.x));
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1642820sk9
    public final long getAssetId() {
        if (this.f6520t instanceof IAssetMessage) {
            return LJIILIIL().getAssetId();
        }
        if (LJIIL() != null) {
            return LJIIL().getAssetId();
        }
        if (LJIIZILJ() != null) {
            IGift gift = LJIIZILJ().getGift();
            if (gift == null) {
                return 0L;
            }
            return gift.getPrimaryEffectId();
        }
        ILiteGiftProtocol iLiteGiftProtocol = this.w;
        if (iLiteGiftProtocol == null) {
            return 0L;
        }
        return iLiteGiftProtocol.getPrimaryEffectId();
    }

    public static Long LJIILJJIL() {
        if (C1644670sn8.LIZIZ() != null && C1644670sn8.LIZIZ().Zk1() != null && C1644670sn8.LIZIZ().Zk1().getValue() != null) {
            Long lValueOf = Long.valueOf(C1644670sn8.LIZIZ().Zk1().getValue().longValue() + 1);
            C1644670sn8.LIZIZ().Zk1().setValue(lValueOf);
            return lValueOf;
        }
        return 0L;
    }

    public final long LJIIJ() {
        IGift gift;
        if (LJIILLIIL() != null) {
            List<SeriesPlayGiftData> list = this.F;
            if (list != null && list.size() > 0) {
                long diamondCount = 0;
                for (int i = 0; i < this.F.size(); i++) {
                    if (this.F.get(i).getGift() != null) {
                        diamondCount += r0.getDiamondCount();
                    }
                }
                if (diamondCount != 0) {
                    return diamondCount;
                }
            }
            if (GiftUtilsKt.LJI(LJIILLIIL()) == null || !(this instanceof C1638530sdE)) {
                return 0L;
            }
            return r3.getDiamondCount();
        }
        if (LJIIL() != null) {
            return LJIIL().getPrice();
        }
        if (LJIIZILJ() == null || (gift = LJIIZILJ().getGift()) == null) {
            return 0L;
        }
        return gift.getDiamondCount();
    }

    public final String LJIJJ() {
        String webcastId;
        if ((this instanceof C1638530sdE) && !C1638080scV.LIZIZ(this)) {
            if (this.x == 0) {
                this.x = LJIILJJIL().longValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(0L));
            sb.append(String.valueOf(this.x));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getFromUserId());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(String.valueOf(this.b));
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(String.valueOf(this.l));
        IBaseUser iBaseUser = this.e;
        if (iBaseUser != null && iBaseUser.getWebcastId() != null) {
            webcastId = this.e.getWebcastId();
        } else {
            webcastId = "";
        }
        sb2.append(webcastId);
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC1642820sk9
    public final String getGiftInfo() {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("giftEnd: ");
        sb.append(this.p);
        sb.append(" ; comboCount: ");
        sb.append(this.f6519m);
        sb.append(" ; combSurplus: ");
        sb.append(this.n);
        sb.append(" ; groupId: ");
        sb.append(this.l);
        sb.append(" ; groupCount");
        sb.append(this.k);
        sb.append(" ; repeatCount");
        if (LJIILLIIL() != null) {
            objValueOf = Integer.valueOf(LJIILLIIL().getRepeatEnd());
        } else {
            objValueOf = "";
        }
        sb.append(objValueOf);
        return StringBuilderCache.release(sb);
    }

    public final IText getTrayDisplayText() {
        String strLIZ;
        C1638610sdM c1638610sdM = (C1638610sdM) C1638650sdQ.LJJIJ.getValue(null, C1638650sdQ.LIZ[31]);
        if (c1638610sdM != null && c1638610sdM.LIZ() != null && c1638610sdM.LIZ().LIZIZ() && this.d != null && (strLIZ = c1638610sdM.LIZ().LIZ()) != null && strLIZ.matches("#[A-Fa-f0-9]+")) {
            ITextFormat defaultFormat = this.d.getDefaultFormat();
            if (defaultFormat != null) {
                defaultFormat.setColor(strLIZ);
            }
            List<ITextPiece> pieces = this.d.getPieces();
            if (pieces != null) {
                for (int i = 0; i < pieces.size(); i++) {
                    ITextPiece iTextPiece = pieces.get(i);
                    if (iTextPiece != null && iTextPiece.getFormat() != null) {
                        iTextPiece.getFormat().setColor(strLIZ);
                    }
                }
            }
        }
        return this.d;
    }

    public final String LJIILL() {
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        if (!C671250QEm.LIZ().LIZ()) {
            boolValueOf = Boolean.FALSE;
        } else {
            if (!(this instanceof C1638530sdE) && !(this instanceof C1638570sdI) && !(this instanceof C1638520sdD)) {
                z = true;
            } else {
                z = false;
            }
            int iLIZIZ = C671250QEm.LIZ().LIZIZ();
            if (z && iLIZIZ > 0 && this.f6519m > iLIZIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (boolValueOf.booleanValue()) {
            return String.format("%d+", Integer.valueOf(C671250QEm.LIZ().LIZIZ()));
        }
        int iIntValue = ((Number) C1638650sdQ.LJJIIJZLJL.getValue(null, C1638650sdQ.LIZ[28])).intValue();
        if (C1638080scV.LIZLLL(this) && (this instanceof C1638530sdE) && iIntValue > 0 && this.f6519m > iIntValue) {
            return String.format("%d+", Integer.valueOf(iIntValue));
        }
        return String.valueOf(this.f6519m);
    }

    public final String LJIJI() {
        List<SeriesPlayGiftData> list;
        String webcastId;
        long j = 0;
        if (((this instanceof C1638530sdE) && !C1638080scV.LIZIZ(this)) || ((list = this.F) != null && !list.isEmpty())) {
            if (this.x == 0) {
                this.x = LJIILJJIL().longValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(0L));
            sb.append(String.valueOf(this.x));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getFromUserId());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(String.valueOf(this.b));
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(String.valueOf(this.l));
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(String.valueOf(this.k));
        IBaseUser iBaseUser = this.e;
        if (iBaseUser != null && iBaseUser.getWebcastId() != null) {
            webcastId = this.e.getWebcastId();
        } else {
            webcastId = "";
        }
        sb2.append(webcastId);
        if (LJIIZILJ() != null) {
            j = this.L;
        }
        sb2.append(String.valueOf(j));
        String strRelease = StringBuilderCache.release(sb2);
        IBaseUser iBaseUser2 = this.f;
        if (iBaseUser2 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("_");
            sb3.append(iBaseUser2.getIdString());
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public final void LJIL(long j) {
        this.y = (int) (this.y + (j - this.f6519m));
        this.f6519m = j;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return LJIJI().equals(((NormalGiftMessage) obj).LJIJI());
    }

    public final int LJI(NormalGiftMessage normalGiftMessage) {
        if (LJIILIIL().getPlayPriority() == normalGiftMessage.LJIILIIL().getPlayPriority()) {
            return (int) 0;
        }
        return normalGiftMessage.LJIILIIL().getPlayPriority() - LJIILIIL().getPlayPriority();
    }

    public final void LJIJJLI(NormalGiftMessage normalGiftMessage) {
        long j = normalGiftMessage.f6519m - this.f6519m;
        long j2 = this.n;
        long j3 = j - j2;
        if (j3 > 0) {
            this.n = (int) (j2 + j3);
            if (C1644670sn8.LIZIZ() != null) {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                ((InterfaceC1616790s4A) giftContextLIZIZ.u1.LIZ(giftContextLIZIZ, GiftContext.p2[67])).LIZ(Boolean.TRUE);
            }
        }
    }

    public final int LJII(NormalGiftMessage normalGiftMessage) {
        long priority;
        long priority2;
        if ((LJIIL() != null && LJIIL().getPrice() > 0) || (normalGiftMessage.LJIIL() != null && normalGiftMessage.LJIIL().getPrice() > 0)) {
            priority = normalGiftMessage.LJIIL().getPrice();
            priority2 = LJIIL().getPrice();
        } else {
            if (LJIIL().getPriority() == normalGiftMessage.LJIIL().getPriority()) {
                return (int) 0;
            }
            priority = normalGiftMessage.LJIIL().getPriority();
            priority2 = LJIIL().getPriority();
        }
        return (int) (priority - priority2);
    }

    @Override // java.lang.Comparable
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public int compareTo(NormalGiftMessage normalGiftMessage) {
        long j;
        int iCompareTo;
        if (normalGiftMessage == null) {
            return 0;
        }
        if (LJIIL() != null && normalGiftMessage.LJIIL() != null) {
            return LJII(normalGiftMessage);
        }
        if (LJIILIIL() != null && normalGiftMessage.LJIILIIL() != null) {
            return LJI(normalGiftMessage);
        }
        long totalMoney = getTotalMoney();
        long totalMoney2 = normalGiftMessage.getTotalMoney();
        if (!this.v) {
            j = totalMoney - totalMoney2;
        } else {
            j = 0;
        }
        if (j == 0) {
            if (normalGiftMessage instanceof C1638570sdI) {
                return -1;
            }
            if (this.f6517J) {
                String strLJIJI = normalGiftMessage.I;
                if (strLJIJI == null) {
                    strLJIJI = normalGiftMessage.LJIJI();
                }
                String strLJIJI2 = this.I;
                if (strLJIJI2 == null) {
                    strLJIJI2 = LJIJI();
                }
                iCompareTo = strLJIJI.compareTo(strLJIJI2);
            } else {
                iCompareTo = normalGiftMessage.LJIJI().compareTo(LJIJI());
            }
            j = iCompareTo;
        }
        if (j < 0) {
            return 1;
        }
        if (j != 0) {
            return -1;
        }
        long j2 = this.G;
        long j3 = normalGiftMessage.G;
        if (j2 > j3) {
            return -1;
        }
        if (j2 < j3) {
            return 1;
        }
        if (!this.K) {
            return 0;
        }
        return -1;
    }

    public final long LJIJ(boolean z) {
        IGift gift;
        long j;
        int diamondCount;
        if (LJIILLIIL() != null) {
            List<SeriesPlayGiftData> list = this.F;
            if (list != null && list.size() > 0) {
                long diamondCount2 = 0;
                for (int i = 0; i < this.F.size(); i++) {
                    if (this.F.get(i).getGift() != null) {
                        diamondCount2 += r0.getDiamondCount();
                    }
                }
                if (diamondCount2 != 0) {
                    return diamondCount2;
                }
            }
            IGift iGiftLJI = GiftUtilsKt.LJI(LJIILLIIL());
            if (iGiftLJI == null) {
                return 0L;
            }
            if ((this instanceof C1638530sdE) && !C1638080scV.LIZIZ(this)) {
                return iGiftLJI.getDiamondCount();
            }
            if (z) {
                j = this.f6519m * this.k;
                diamondCount = iGiftLJI.getDiamondCount();
            } else {
                j = (this.f6519m + this.n) * this.k;
                diamondCount = iGiftLJI.getDiamondCount();
            }
            return j * diamondCount;
        }
        if (LJIIL() != null) {
            return LJIIL().getPrice();
        }
        if (LJIIZILJ() == null || (gift = LJIIZILJ().getGift()) == null) {
            return 0L;
        }
        return gift.getDiamondCount();
    }

    public final void setTimeStampMap(int i, long j) {
        this.j.put(Integer.valueOf(i), Long.valueOf(j));
    }

    public NormalGiftMessage(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
