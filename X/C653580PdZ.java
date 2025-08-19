package X;

import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653580PdZ extends C1627510sLS {
    public static final C652510Pbq G;
    public static final /* synthetic */ KProperty<Object>[] H;
    public final C951570alE A;
    public final C951570alE B;
    public List<C660770PpA> C;
    public long D;
    public long E;
    public long F;
    public long b;
    public final C951570alE c;
    public long d;
    public Long e;
    public String f;
    public String g;
    public C655530Pgi h;
    public final PracticeSongModel i;
    public C653490PdQ j;
    public C653900Pe5 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f1963m;
    public SoloKtvRecordManager n;
    public String o;
    public Long p;
    public final C951570alE q;
    public InterfaceC653400PdH r;
    public final DownloadServiceImpl s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1964t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public String z;

    public final InterfaceC1162704Zy<MusicPanel> al1() {
        return (InterfaceC1162704Zy) this.q.LIZ(this, H[1]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.v.LIZ(this, H[3]);
    }

    public final InterfaceC1162704Zy<Integer> dl1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, H[2]);
    }

    public final SegmentSelectResult bl1() {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C653490PdQ c653490PdQ = this.j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
            return c653890Pe4LIZIZ.LJII();
        }
        return null;
    }

    public final void Zk1() {
        Long l = this.e;
        if (l != null) {
            this.d += System.currentTimeMillis() - l.longValue();
            this.e = null;
            return;
        }
        this.e = Long.valueOf(System.currentTimeMillis());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C653580PdZ.class, "singFlag", "getSingFlag()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C653580PdZ.class, "curMusicPanel", "getCurMusicPanel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C653580PdZ.class, "isInSoloKtvPage", "isInSoloKtvPage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C653580PdZ.class, "wiredHeadsetConnectState", "getWiredHeadsetConnectState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C653580PdZ.class, "wirelessHeadsetState", "getWirelessHeadsetState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C653580PdZ.class, "wiredHeadsetActiveState", "getWiredHeadsetActiveState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C653580PdZ.class, "musicDataReady", "getMusicDataReady()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C653580PdZ.class, "musicDownloadResourceData", "getMusicDownloadResourceData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C653580PdZ.class, "hideBannerIfNeed", "getHideBannerIfNeed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        H = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        G = new C652510Pbq();
    }

    public C653580PdZ() {
        C183Q.LIZ(C653580PdZ.class, this);
        C654920Pfj.b = this;
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = "first";
        this.g = "entrance";
        this.i = new PracticeSongModel();
        this.l = "";
        this.q = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.s = new DownloadServiceImpl();
        this.f1964t = true;
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.A = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.B = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final void fl1(String str) {
        String str2 = this.f;
        if (Intrinsics.areEqual(str2, "first")) {
            this.g = "entrance";
        } else {
            this.g = str2;
        }
        this.f = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r2.equals("search_card") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r2.equals("search_music") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (r2.equals("banner_order") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0070, code lost:
    
        if (r2.equals("banner_ready") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        r1.f1963m = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0083, code lost:
    
        r1.f1963m = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.l = r2
            int r0 = r2.hashCode()
            switch(r0) {
                case -1018706016: goto L12;
                case -562830579: goto L1e;
                case -539748537: goto L2a;
                case 4212739: goto L33;
                case 109400031: goto L3f;
                case 318756327: goto L4c;
                case 457496782: goto L58;
                case 1013602427: goto L61;
                case 1015982800: goto L6a;
                case 1862666772: goto L73;
                default: goto Le;
            }
        Le:
            r0 = 0
            r1.f1963m = r0
            return
        L12:
            java.lang.String r0 = "voice_ktv"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 4
            r1.f1963m = r0
            return
        L1e:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 2
            r1.f1963m = r0
            return
        L2a:
            java.lang.String r0 = "search_card"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto Le
        L33:
            java.lang.String r0 = "solo_ktv_detail"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 5
            r1.f1963m = r0
            return
        L3f:
            java.lang.String r0 = "share"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 8
            r1.f1963m = r0
            return
        L4c:
            java.lang.String r0 = "solo_ktv_detail_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 6
            r1.f1963m = r0
            return
        L58:
            java.lang.String r0 = "search_music"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto Le
        L61:
            java.lang.String r0 = "banner_order"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L83
            goto Le
        L6a:
            java.lang.String r0 = "banner_ready"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L83
            goto Le
        L73:
            java.lang.String r0 = "navigation"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r0 = 7
            r1.f1963m = r0
            return
        L7f:
            r0 = 3
            r1.f1963m = r0
            return
        L83:
            r0 = 1
            r1.f1963m = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C653580PdZ.el1(java.lang.String):void");
    }
}
