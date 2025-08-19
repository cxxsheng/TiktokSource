package Y;

import X.C0TDB;
import X.C0TH7;
import X.C0U93;
import X.C0UCE;
import X.C0UD0;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C1374920lm3;
import X.C679090Qdc;
import X.C745360T5n;
import X.C748930TJg;
import X.C764590TsE;
import X.C768780Tyz;
import X.C769110TzW;
import X.C770080U2p;
import X.C770110U2s;
import X.InterfaceC732090Sgu;
import X.InterfaceC767530Twy;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.challenge.recommend.RecommendHashTagResponse;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.android.ugc.aweme.tools.infini.slotedit.CutItemFunction;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AObserverS248S0100000_18 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
        }
    }

    public AObserverS248S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$2(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        ((C770080U2p) aObserverS248S0100000_18.l0).a.postValue(C770110U2s.LIZ((RecommendHashTagResponse) obj));
    }

    public static final void onChanged$0(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        ((C770080U2p) ViewModelProviders.of((Fragment) aObserverS248S0100000_18.l0).get(C770080U2p.class)).a.postValue(C770110U2s.LIZ((RecommendHashTagResponse) obj));
    }

    public static final void onChanged$1(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        ((C770080U2p) IExternalService.Companion.getOrDefault().singleCreationService().getViewModelProviderCompat((FragmentActivity) aObserverS248S0100000_18.l0).get(C770080U2p.class)).a.postValue(C770110U2s.LIZ((RecommendHashTagResponse) obj));
    }

    public static final void onChanged$7(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).floatValue() > 0.0f || ((Number) it.getSecond()).floatValue() > 0.0f) {
            ((InfiniShareToStoryComponent) aObserverS248S0100000_18.l0).setState(AFLambdaS375S0000000_18.get$arr$(230));
        }
    }

    public static final void onChanged$3(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObserverS248S0100000_18.l0;
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        if (videoPublishEditModel != null && videoPublishEditModel.getCommerceModel() != null && c0th7.F.getCommerceModel().getMission() != null) {
            String id = c0th7.F.getCommerceModel().getMission().getId();
            if (id != null && !id.equals("0")) {
                List<CoCreatorModel> coCreatorModel = c0th7.F.getCommerceModel().getCoCreatorModel();
                if (coCreatorModel != null && !coCreatorModel.isEmpty()) {
                    c0th7.y2.LJIIJ(coCreatorModel);
                } else {
                    c0th7.y2.LIZIZ();
                }
                if (c0th7.NV()) {
                    c0th7.y2.LIZLLL();
                    return;
                } else {
                    c0th7.y2.LJIIL();
                    return;
                }
            }
            c0th7.y2.LJIIIIZZ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.LIZLLL(), java.lang.Boolean.TRUE) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$8(Y.AObserverS248S0100000_18 r4, java.lang.Object r5) {
        /*
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.String r0 = "<destruct>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r2 = r5.getFirst()
            java.lang.Object r1 = r5.getSecond()
            X.0ljd r0 = X.C1373420ljd.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent r0 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent) r0
            X.0UC9 r0 = r0.s0()
            if (r0 == 0) goto L69
            boolean r0 = r0.U()
            if (r0 != 0) goto L69
        L27:
            r1 = 1
        L28:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent r0 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = X.C1831270xe6.LIZ(r0)
            if (r0 == 0) goto L66
            if (r1 == 0) goto L70
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent r3 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent) r3
            X.0QfL r2 = r3.f13354m
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent.x
            r0 = 11
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0UCb r0 = (X.InterfaceC772540UCb) r0
            if (r0 == 0) goto L5e
            X.0R5y r0 = r0.LIZLLL()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L70
        L5e:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent r0 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent) r0
            r0.show()
            return
        L66:
            if (r1 == 0) goto L70
            goto L5e
        L69:
            com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason r0 = com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason.GenericTemplate
            if (r1 != r0) goto L6e
            goto L27
        L6e:
            r1 = 0
            goto L28
        L70:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent r0 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent) r0
            r0.hide()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS248S0100000_18.onChanged$8(Y.AObserverS248S0100000_18, java.lang.Object):void");
    }

    public static final void onChanged$9(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZ;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        if (Intrinsics.areEqual(pair.getFirst(), C1373420ljd.LIZ)) {
            GenericTemplateEntranceComponent genericTemplateEntranceComponent = (GenericTemplateEntranceComponent) aObserverS248S0100000_18.l0;
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) genericTemplateEntranceComponent.d.getValue(genericTemplateEntranceComponent, GenericTemplateEntranceComponent.x[2]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null && (c1374920lm3LIZ = c0u93LIZLLL.LIZ()) != null && Intrinsics.areEqual(c1374920lm3LIZ.getValue(), Boolean.TRUE)) {
                ((GenericTemplateEntranceComponent) aObserverS248S0100000_18.l0).D0(true);
                return;
            }
        }
        ((GenericTemplateEntranceComponent) aObserverS248S0100000_18.l0).D0(false);
        C0UD0 c0ud0X0 = ((GenericTemplateEntranceComponent) aObserverS248S0100000_18.l0).x0();
        if (c0ud0X0 == null) {
            return;
        }
        c0ud0X0.bC("ui_area_change", false, false);
    }

    public static final void onChanged$10(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        Object first;
        MediaItem mediaItem;
        CutItemFunction cutItemFunction;
        C769110TzW c769110TzW;
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ;
        Pair pair = (Pair) obj;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (first == GenericTemplateCutApi.CutFrom.SlotEdit && (mediaItem = (MediaItem) pair.getSecond()) != null && (c769110TzW = (cutItemFunction = (CutItemFunction) aObserverS248S0100000_18.l0).h) != null && (interfaceC732090SguLJJLIIJ = cutItemFunction.LIZIZ().r5().getEditor().LJIIJ().LJJLIIJ(c769110TzW.LIZ)) != null) {
            if (Intrinsics.areEqual(mediaItem.getType(), UGCMonitor.TYPE_VIDEO)) {
                interfaceC732090SguLJJLIIJ.LJIIJJI(interfaceC732090SguLJJLIIJ.LJIILLIIL().getSpeed(), mediaItem.getSourceStartTime(), c769110TzW.LIZIZ + mediaItem.getSourceStartTime(), c769110TzW.LIZJ, c769110TzW.LIZLLL, "CutItemFunction");
            }
            interfaceC732090SguLJJLIIJ.LJIIIIZZ(TuplesKt.to(Float.valueOf(mediaItem.getCrop().getUpperLeftX()), Float.valueOf(mediaItem.getCrop().getUpperLeftY())), TuplesKt.to(Float.valueOf(mediaItem.getCrop().getLowerRightX()), Float.valueOf(mediaItem.getCrop().getLowerRightY())));
            C0UCE c0uceLIZ = ((CutItemFunction) aObserverS248S0100000_18.l0).LIZ();
            if (c0uceLIZ != null) {
                c0uceLIZ.i30();
            }
            C0UCE c0uceLIZ2 = ((CutItemFunction) aObserverS248S0100000_18.l0).LIZ();
            if (c0uceLIZ2 != null) {
                c0uceLIZ2.dj1();
            }
        }
    }

    public static final void onChanged$4(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        boolean z;
        int iLJ;
        C0TH7 c0th7 = (C0TH7) aObserverS248S0100000_18.l0;
        boolean z2 = false;
        if (c0th7.F == null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        if (videoPublishEditModel != null && videoPublishEditModel.getEditPermissionModel() != null) {
            iLJ = C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.OLD_VIDEO_PUBLISH_FRAGMENT, C0TDB.LJIILIIL(c0th7.F).LIZ), c0th7.F.getEditPermissionModel());
        } else {
            iLJ = -1;
        }
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1>>>isModelNull:");
        sb.append(boolValueOf);
        sb.append(" privateType:");
        sb.append(iLJ);
        sb.append(" ,isFirstSetPermission = ");
        sb.append(c0th7.V);
        videoSyncModel.videoSyncStatusLog("isPublic", StringBuilderCache.release(sb));
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        videoSyncModel.setPublic(!privacyPermissionService.isNonPublicProduction(c0th7.F));
        new AObjectS498S0100000_18(c0th7, 12);
        if (c0th7.V) {
            c0th7.V = false;
            if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null) {
                privacyPermissionService.getPublishAdvanceSettingManagerProxy().LIZ(c0th7.F, c0th7.e);
            }
            videoSyncModel.videoSyncStatusLog("init_fragment", ">>> mPermissionLiveData onChanged ");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(">>> mPermissionLiveData >>> PrivacyPermissionService.INSTANCE.getPublishAdvanceSettingManagerProxy() != null = ");
        if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null) {
            z2 = true;
        }
        sb2.append(z2);
        videoSyncModel.videoSyncStatusLog("init_fragment", StringBuilderCache.release(sb2));
        if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() == null) {
            return;
        }
        privacyPermissionService.getPublishAdvanceSettingManagerProxy().LJIIL(c0th7.F, c0th7.d, c0th7.e);
        c0th7.oW();
    }

    public static final void onChanged$5(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        boolean z;
        boolean z2;
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        InterfaceC767530Twy interfaceC767530TwyX1;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZ;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        boolean z3 = true;
        if (Intrinsics.areEqual(pair.getFirst(), C1373420ljd.LIZ) && (interfaceC767530TwyX1 = ((InfiniSlideSlipBottomStickerComponent) aObserverS248S0100000_18.l0).x1()) != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyX1)) != null && (c1374920lm3LIZ = c0u93LIZLLL.LIZ()) != null && Intrinsics.areEqual(c1374920lm3LIZ.getValue(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aObserverS248S0100000_18.l0;
        infiniSlideSlipBottomStickerComponent.T1 = !z;
        InterfaceC767530Twy interfaceC767530TwyX12 = infiniSlideSlipBottomStickerComponent.x1();
        if (interfaceC767530TwyX12 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX12)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null && C768780Tyz.LIZJ(C764590TsE.LIZ(listLIZIZ))) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !z2;
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) aObserverS248S0100000_18.l0;
        if (!z || !z4) {
            z3 = false;
        }
        infiniSlideSlipBottomStickerComponent2.V1 = z3;
        if (z) {
            infiniSlideSlipBottomStickerComponent2.R2();
            return;
        }
        View view = infiniSlideSlipBottomStickerComponent2.b1;
        if (view != null) {
            C679090Qdc.LIZIZ(view);
        }
        ((InfiniSlideSlipBottomStickerComponent) aObserverS248S0100000_18.l0).LLLLLLLZIL("", false, false, true, -1);
    }

    public static final void onChanged$6(AObserverS248S0100000_18 aObserverS248S0100000_18, Object obj) {
        boolean z;
        boolean z2;
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        InterfaceC767530Twy interfaceC767530TwyA0;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LIZ;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        boolean z3 = true;
        if (Intrinsics.areEqual(pair.getFirst(), C1373420ljd.LIZ) && (interfaceC767530TwyA0 = ((InfiniSlideEntranceComponent) aObserverS248S0100000_18.l0).A0()) != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyA0)) != null && (c1374920lm3LIZ = c0u93LIZLLL.LIZ()) != null && Intrinsics.areEqual(c1374920lm3LIZ.getValue(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        InfiniSlideEntranceComponent infiniSlideEntranceComponent = (InfiniSlideEntranceComponent) aObserverS248S0100000_18.l0;
        infiniSlideEntranceComponent.o = !z;
        InterfaceC767530Twy interfaceC767530TwyA02 = infiniSlideEntranceComponent.A0();
        if (interfaceC767530TwyA02 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyA02)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null && C768780Tyz.LIZJ(C764590TsE.LIZ(listLIZIZ))) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !z2;
        InfiniSlideEntranceComponent infiniSlideEntranceComponent2 = (InfiniSlideEntranceComponent) aObserverS248S0100000_18.l0;
        if (!z || !z4) {
            z3 = false;
        }
        infiniSlideEntranceComponent2.p = z3;
        if (z) {
            infiniSlideEntranceComponent2.R2();
        } else {
            infiniSlideEntranceComponent2.hide();
            ((InfiniSlideEntranceComponent) aObserverS248S0100000_18.l0).z0().LLLLLLLZIL("", false, false, true, -1);
        }
    }
}
