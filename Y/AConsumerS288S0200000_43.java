package Y;

import X.AnonymousClass1711;
import X.AnonymousClass1714;
import X.C0PPS;
import X.C1486800ogV;
import X.C1641790siU;
import X.C1645910sp8;
import X.C1649330sue;
import X.C1649480sut;
import X.C17A0;
import X.C21105217bj;
import X.C21128117fQ;
import X.C21128817fX;
import X.C21143417ht;
import X.C21143817hx;
import X.C21159317kS;
import X.C21160617kf;
import X.C21165817lV;
import X.C21172817md;
import X.C21172917me;
import X.C21179117ne;
import X.C21201317rE;
import X.C21223317um;
import X.InterfaceC1645930spA;
import X.InterfaceC21128917fY;
import X.InterfaceC21156717k2;
import X.InterfaceC21213017t7;
import X.InterfaceC21216617th;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.panel.aio.PanelMode;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.recharge.platform.service.PayService;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AConsumerS288S0200000_43 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$3(AConsumerS288S0200000_43 aConsumerS288S0200000_43, Object obj) {
        long waitSeconds;
        C17A0 c17a0 = (C17A0) aConsumerS288S0200000_43.l0;
        ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage = (ILinkMicBattlePrecisionMatchMessage) aConsumerS288S0200000_43.l1;
        c17a0.e++;
        IBattlePrecisionMatch precisionMatch = iLinkMicBattlePrecisionMatchMessage.getPrecisionMatch();
        if (precisionMatch != null) {
            if (precisionMatch.getWaitSeconds() > 0) {
                waitSeconds = precisionMatch.getWaitSeconds();
            } else {
                waitSeconds = 15;
                if (precisionMatch == null) {
                    return;
                }
            }
            if (c17a0.e == waitSeconds) {
                AnonymousClass1711 anonymousClass1711LIZ = AnonymousClass1711.LIZIZ.LIZ();
                long precisionMatchId = precisionMatch.getPrecisionMatchId();
                Iterator it = ((ArrayList) anonymousClass1711LIZ.LIZ).iterator();
                while (it.hasNext()) {
                    ((AnonymousClass1714) it.next()).LIZ(precisionMatchId);
                }
            }
        }
    }

    public static final void accept$1(AConsumerS288S0200000_43 aConsumerS288S0200000_43, Object obj) {
        C21165817lV c21165817lV = (C21165817lV) aConsumerS288S0200000_43.l0;
        Intrinsics.checkNotNull((Order) aConsumerS288S0200000_43.l1);
        Intrinsics.checkNotNull(obj);
        c21165817lV.getClass();
        if (obj instanceof PayService.PayProgress) {
            int i = C21172917me.LIZJ[((PayService.PayProgress) obj).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c21165817lV.e.LIZJ.LIZJ(C21143817hx.LJIIIZ);
                        C21159317kS.LIZ(c21165817lV.e, true);
                        C21159317kS.LIZIZ(c21165817lV.e, false);
                        return;
                    }
                    return;
                }
                C21159317kS.LIZ(c21165817lV.e, true);
                return;
            }
            if (((InterfaceC21156717k2) c21165817lV.e.LJFF.LIZIZ).LJIIIZ() && c21165817lV.e.LJIIIZ.getPanelMode() != PanelMode.NO_PASSWD_MODE.getMode()) {
                C21159317kS.LIZIZ(c21165817lV.e, true);
                return;
            }
            if (!C21160617kf.LIZIZ((InterfaceC21156717k2) c21165817lV.e.LJFF.LIZIZ) && C21105217bj.LIZ().LIZ()) {
                int iLIZIZ = C21105217bj.LIZ().LIZIZ();
                if (iLIZIZ != 1) {
                    if (iLIZIZ == 2) {
                        C21159317kS.LIZ(c21165817lV.e, false);
                    }
                } else {
                    C21159317kS.LIZ(c21165817lV.e, true);
                }
                C21159317kS.LIZIZ(c21165817lV.e, true);
                return;
            }
            C21159317kS.LIZ(c21165817lV.e, true);
            C21159317kS.LIZIZ(c21165817lV.e, false);
            return;
        }
        if (!(obj instanceof IExchangeService.ExchangeProgress) || C21172917me.LIZIZ[((IExchangeService.ExchangeProgress) obj).ordinal()] != 1) {
            return;
        }
        C21159317kS.LIZ(c21165817lV.e, false);
        C21159317kS.LIZIZ(c21165817lV.e, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$2(AConsumerS288S0200000_43 aConsumerS288S0200000_43, Object obj) {
        RechargePanelWidgetComposite rechargePanelWidgetComposite = (RechargePanelWidgetComposite) aConsumerS288S0200000_43.l0;
        Intrinsics.checkNotNull(obj);
        rechargePanelWidgetComposite.getClass();
        if (obj instanceof PayService.PayProgress) {
            int i = C21172817md.LIZLLL[((PayService.PayProgress) obj).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C21179117ne c21179117ne = rechargePanelWidgetComposite.v;
                        if (c21179117ne != null) {
                            c21179117ne.g = System.currentTimeMillis();
                        }
                        C21143417ht value = rechargePanelWidgetComposite.a.gl1().getValue();
                        if (value != null) {
                            value.LIZJ(C21143817hx.LJIIIZ);
                        }
                        rechargePanelWidgetComposite.a.g.onNext(Boolean.TRUE);
                        FrameLayout frameLayout = rechargePanelWidgetComposite.d;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                rechargePanelWidgetComposite.a.g.onNext(Boolean.TRUE);
                return;
            }
            if (((Boolean) rechargePanelWidgetComposite.a.f.LJIJJ.c).booleanValue() && rechargePanelWidgetComposite.x != RechargePanelWidgetComposite.Mode.NO_PASSWORD) {
                FrameLayout frameLayout2 = rechargePanelWidgetComposite.d;
                if (frameLayout2 == null) {
                    return;
                }
                frameLayout2.setVisibility(0);
                return;
            }
            if (!((Boolean) rechargePanelWidgetComposite.a.f.LJIILLIIL.c).booleanValue() && C21105217bj.LIZ().LIZ()) {
                int iLIZIZ = C21105217bj.LIZ().LIZIZ();
                if (iLIZIZ != 1) {
                    if (iLIZIZ == 2) {
                        rechargePanelWidgetComposite.a.g.onNext(Boolean.FALSE);
                    }
                } else {
                    rechargePanelWidgetComposite.a.g.onNext(Boolean.TRUE);
                }
                FrameLayout frameLayout3 = rechargePanelWidgetComposite.d;
                if (frameLayout3 == null) {
                    return;
                }
                frameLayout3.setVisibility(0);
                return;
            }
            rechargePanelWidgetComposite.a.g.onNext(Boolean.TRUE);
            FrameLayout frameLayout4 = rechargePanelWidgetComposite.d;
            if (frameLayout4 == null) {
                return;
            }
            frameLayout4.setVisibility(8);
            return;
        }
        if (!(obj instanceof IExchangeService.ExchangeProgress) || C21172817md.LIZJ[((IExchangeService.ExchangeProgress) obj).ordinal()] != 1) {
            return;
        }
        rechargePanelWidgetComposite.a.g.onNext(Boolean.FALSE);
        FrameLayout frameLayout5 = rechargePanelWidgetComposite.d;
        if (frameLayout5 == null) {
            return;
        }
        frameLayout5.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS288S0200000_43 aConsumerS288S0200000_43, Object obj) {
        InterfaceC21216617th interfaceC21216617thLIZIZ;
        String strLIZ;
        long jLongValue = ((Number) C1649330sue.LJJJJ.getValue(null, C1649330sue.LIZ[42])).longValue();
        if (((Boolean) C21201317rE.LJIIJJI.getValue(null, C21201317rE.LIZ[10])).booleanValue() && System.currentTimeMillis() - jLongValue < 86400000) {
            return;
        }
        if (jLongValue == 0) {
            C1649330sue.LJJI(System.currentTimeMillis());
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ == null || (interfaceC21216617thLIZIZ = interfaceC1645930spALIZ.LIZIZ()) == null || (strLIZ = interfaceC21216617thLIZIZ.LIZ()) == null || strLIZ.length() == 0) {
            return;
        }
        File file = new File(strLIZ);
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete useless resource failed: not found root path: ");
            sb.append(strLIZ);
            C21223317um.LIZJ(4, "AssetsService", StringBuilderCache.release(sb), null);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
        ArrayList arrayList = new ArrayList();
        InterfaceC21128917fY interfaceC21128917fYLJIIJ = ((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).LJIIJ();
        if (interfaceC21128917fYLJIIJ != null && interfaceC21128917fYLJIIJ.getEnable()) {
            File file2 = new File(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).b);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, fileArrListFiles);
            File[] fileArrListFiles2 = file2.listFiles();
            if (fileArrListFiles2 != null && fileArrListFiles2.length > 0) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, fileArrListFiles2);
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            File file3 = (File) next;
            if (file3.exists()) {
                String name = file3.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Iterator it2 = ((List) aConsumerS288S0200000_43.l0).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        IAssetsModel iAssetsModel = (IAssetsModel) it2.next();
                        if (C1649480sut.LIZIZ(iAssetsModel, name)) {
                            InterfaceC21213017t7 interfaceC21213017t7 = ((AssetsService) aConsumerS288S0200000_43.l1).k;
                            if (interfaceC21213017t7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
                                interfaceC21213017t7 = null;
                            }
                            C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModel, 0);
                            if (c21128817fXLIZ == null || !TextUtils.equals(name, c21128817fXLIZ.LIZJ)) {
                            }
                        }
                    } else if (!"zip".equals(file3.getName())) {
                        C0PPS.LIZIZ(file3);
                        i++;
                        if (name.length() == 32) {
                            C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
                            if (name.length() != 0) {
                                c21128117fQ.c.remove(name);
                            }
                        }
                    }
                }
            }
        }
        C1649330sue.LJJI(System.currentTimeMillis());
        if (i <= 0) {
            return;
        }
        C1641790siU.LJII(i, 1);
    }

    public AConsumerS288S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
