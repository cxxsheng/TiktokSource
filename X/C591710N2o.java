package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveBigCard;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0N2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C591710N2o extends BaseViewHolder implements InterfaceC586980MtR, InterfaceC586990MtS {
    public boolean A;
    public boolean B;
    public Long C;
    public long D;
    public long E;
    public final TransmitHandler F;
    public final C591730N2q G;
    public int H;
    public final Fragment p;
    public final View q;
    public final int r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final C586590Mso f1818t;
    public final C591040Mzz u;
    public final String v;
    public final String w;
    public boolean x;
    public LiveCardData y;
    public String z;

    public boolean l2() {
        return this instanceof NativeLiveBigCard;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return true;
    }

    public String o2() {
        return "";
    }

    @Override // X.InterfaceC586990MtS
    public final void c1() {
        if (l2() && C591760N2t.LIZIZ.isShowingFloatLive()) {
            r2(false);
        }
    }

    public final String m2() {
        if (!HybridAppInfoService.INSTANCE.isToutiao() && !Intrinsics.areEqual(ToolsKt.LJIIIZ(this).get("page_name"), "order_homepage")) {
            return "xtab_homepage";
        }
        return "order_center";
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onRelease() {
        super.onRelease();
        C586590Mso c586590Mso = this.f1818t;
        c586590Mso.getClass();
        c586590Mso.LIZIZ.remove(this);
        C586590Mso c586590Mso2 = this.f1818t;
        c586590Mso2.getClass();
        c586590Mso2.LIZ.remove(this);
        if (l2()) {
            r2(false);
        }
    }

    public void p2(boolean z) {
        String str = this.z;
        if (str != null && this.u != null) {
            C591040Mzz.LIZIZ(str, z);
        }
    }

    @Override // X.InterfaceC586980MtR
    public final void LJ(boolean z) {
        String str;
        if (l2()) {
            C591760N2t c591760N2t = C591760N2t.LIZIZ;
            if (c591760N2t.isShowingFloatLive() && (str = this.z) != null && this.u != null && !C591040Mzz.LIZ(str)) {
                c591760N2t.toggleLiveAudio(!z);
            }
        }
    }

    public final void q2(double d) {
        boolean z;
        if (l2() && !this.x) {
            if (d <= 0.2d) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsShowingFloatLive = C591760N2t.LIZIZ.isShowingFloatLive();
            if (!z) {
                if (!zIsShowingFloatLive || this.B) {
                    return;
                }
            } else if (zIsShowingFloatLive || this.A) {
                return;
            }
            r2(z);
        }
    }

    public final void r2(final boolean z) {
        LiveCardData.Live live;
        String roomId;
        Long longOrNull;
        LiveCardData liveCardData = this.y;
        if (liveCardData != null && (live = liveCardData.getLive()) != null && (roomId = live.getRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId)) != null) {
            final long jLongValue = longOrNull.longValue();
            final RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C589700Mxp.LIZLLL(110), C589700Mxp.LIZLLL(196));
            layoutParams.addRule(12);
            layoutParams.addRule(11);
            layoutParams.bottomMargin = C589700Mxp.LIZLLL(165) + C589700Mxp.LIZLLL(Integer.valueOf(this.r));
            final View view = this.q;
            if (view != null && (view instanceof FrameLayout) && view != null) {
                final HashMap map = new HashMap();
                LiveCardData liveCardData2 = this.y;
                if (liveCardData2 != null && liveCardData2.getSchema() != null) {
                    String strO2 = o2();
                    if (!TextUtils.isEmpty(strO2)) {
                        Uri uri = Uri.parse(strO2);
                        map.put("enter_from_merge", m2());
                        String queryParameter = uri.getQueryParameter("enter_method");
                        String str = "";
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        map.put("enter_method", queryParameter);
                        map.put("previous_page", ToolsKt.LJI(82, this));
                        String queryParameter2 = uri.getQueryParameter("ecom_live_params");
                        if (queryParameter2 != null) {
                            str = queryParameter2;
                        }
                        map.put("ecom_live_params", str);
                    }
                }
                this.F.post(new Runnable() { // from class: X.0N2p
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zLIZ;
                        C591710N2o c591710N2o = this.a;
                        Fragment fragment = c591710N2o.p;
                        if (fragment != null) {
                            boolean z2 = z;
                            View view2 = view;
                            long j = jLongValue;
                            HashMap<String, String> map2 = map;
                            RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                            C591760N2t c591760N2t = C591760N2t.LIZIZ;
                            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.FrameLayout");
                            FrameLayout frameLayout = (FrameLayout) view2;
                            String str2 = c591710N2o.z;
                            if (str2 != null && c591710N2o.u != null) {
                                zLIZ = C591040Mzz.LIZ(str2);
                            } else {
                                zLIZ = true;
                            }
                            c591760N2t.showOrHideFloatLive(z2, fragment, frameLayout, null, j, zLIZ, map2, layoutParams2, true);
                            if (z2) {
                                C591750N2s c591750N2s = C591750N2s.LIZ;
                                C591730N2q c591730N2q = c591710N2o.G;
                                c591750N2s.getClass();
                                C591750N2s.LIZ(c591730N2q);
                                c591710N2o.A = true;
                                c591710N2o.B = false;
                                return;
                            }
                            C591750N2s.LIZ.getClass();
                            C591750N2s.LIZ(null);
                            c591710N2o.A = false;
                            c591710N2o.B = true;
                        }
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScrollStateChange(int i, double d) {
        super.onListScrollStateChange(i, d);
        if (l2()) {
            this.H = i;
            if (i == 2 && d < 1.0d) {
                q2(0.0d);
            } else {
                q2(d);
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScroll(int i, int i2, double d) {
        super.onListScroll(i, i2, d);
        if (l2()) {
            if (this.H == 2 && d < 0.5d) {
                q2(0.0d);
            } else {
                q2(d);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0N2q] */
    public C591710N2o(View itemView, Fragment fragment, View view, int i, Integer num, C586590Mso pageStateChangeObserver, C591040Mzz c591040Mzz, String str, String str2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(pageStateChangeObserver, "pageStateChangeObserver");
        this.p = fragment;
        this.q = view;
        this.r = i;
        this.s = num;
        this.f1818t = pageStateChangeObserver;
        this.u = c591040Mzz;
        this.v = str;
        this.w = str2;
        this.D = System.currentTimeMillis();
        this.E = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseLiveViewHolder_<init>_handler");
        this.F = transmitHandler;
        this.G = new C0NFD() { // from class: X.0N2q
            @Override // X.C0NFD
            public final void onReturnClick() {
            }

            @Override // X.C0NFD
            public final void onShow() {
                C591700N2n.LJ(this.LIZ, null, false);
                this.LIZ.B = false;
            }

            @Override // X.C0NFD
            public final void onClick() {
                C591700N2n.LJ(this.LIZ, "enter", true);
                C591750N2s.LIZ.getClass();
                C591750N2s.LIZ(null);
                C591710N2o c591710N2o = this.LIZ;
                c591710N2o.A = false;
                c591710N2o.x = true;
                c591710N2o.p2(true);
            }

            @Override // X.C0NFD
            public final void onMuteButtonClick(boolean z) {
                this.LIZ.p2(z);
            }

            @Override // X.C0NFD
            public final void onClose(boolean z) {
                C591710N2o c591710N2o = this.LIZ;
                c591710N2o.x = z;
                if (z) {
                    c591710N2o.p2(true);
                    C591700N2n.LJ(this.LIZ, "close", true);
                    this.LIZ.A = false;
                }
                C591750N2s.LIZ.getClass();
                C591750N2s.LIZ(null);
            }
        };
        pageStateChangeObserver.getClass();
        pageStateChangeObserver.LIZ.add(this);
        pageStateChangeObserver.LIZIZ.add(this);
    }
}
