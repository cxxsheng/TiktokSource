package cn.everphoto.template_panel.viewModel;

import X.C1112660ex3;
import X.C1377920lqt;
import X.C1377930lqu;
import X.C765450Ttc;
import X.InterfaceC1377840lql;
import X.InterfaceC1378100lrB;
import X.InterfaceC1378110lrC;
import X.InterfaceC1378130lrE;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.bytedance.ies.cutsameconsumer.templatemodel.CanvasConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CutSameTemplateViewModel extends ViewModel {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f5120X = 0;
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public final MutableLiveData<ArrayList<EpTemplateWrapper>> E;
    public final MutableLiveData F;
    public final MutableLiveData<Pair<TemplateModel, Integer>> G;
    public final MutableLiveData H;
    public final MutableLiveData<Pair<NLETemplateModel, Integer>> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData f5121J;
    public final MutableLiveData<Boolean> K;
    public final MutableLiveData L;
    public final MutableLiveData<Boolean> M;
    public final MutableLiveData N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Boolean> f5122O;
    public final MutableLiveData P;
    public final MutableLiveData<EpTemplateWrapper> Q;
    public final MutableLiveData R;
    public final MutableLiveData S;
    public final MutableLiveData<EpTemplateWrapper> T;
    public final MutableLiveData U;
    public final MutableLiveData<EpTemplateWrapper> V;
    public final MutableLiveData W;
    public Resources a;
    public InterfaceC1378130lrE b;
    public InterfaceC1378110lrC c;
    public EpTemplateWrapper g;
    public EpTemplateWrapper h;
    public EpTemplateWrapper i;
    public TemplateModel j;
    public NLETemplateModel k;
    public InterfaceC1377840lql l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1378100lrB f5123m;
    public List<EpTemplate> n;
    public long o;
    public TemplateModel p;
    public NLETemplateModel q;
    public C1377930lqu x;
    public final MutableLiveData<Pair<Boolean, Long>> z;
    public boolean d = true;
    public boolean e = true;
    public long f = -1;
    public final ArrayList<EpTemplateWrapper> r = new ArrayList<>();
    public final ArrayList<EpTemplateWrapper> s = new ArrayList<>();

    /* renamed from: t, reason: collision with root package name */
    public boolean f5124t = true;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 22));
    public String v = "";
    public Function1<? super EpTemplate, Boolean> w = AFLambdaS387S0000000_29.get$arr$(2);
    public int y = 3;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Yk1() {
        EpTemplate epTemplate;
        Function1<? super EpTemplate, Boolean> function1 = this.w;
        EpTemplateWrapper epTemplateWrapper = (EpTemplateWrapper) this.R.getValue();
        if (epTemplateWrapper != null) {
            epTemplate = epTemplateWrapper.getEpTemplate();
        } else {
            epTemplate = null;
        }
        return function1.invoke(epTemplate).booleanValue();
    }

    public final int Zk1() {
        CanvasConfig canvasConfigLIZ;
        if (!Yk1()) {
            TemplateModel templateModel = this.p;
            if (templateModel != null && (canvasConfigLIZ = templateModel.LIZ()) != null) {
                canvasConfigLIZ.LIZ();
                return (int) CanvasConfig.getHeightNative(canvasConfigLIZ.LIZ);
            }
            return 0;
        }
        NLETemplateModel nLETemplateModel = this.q;
        if (nLETemplateModel != null) {
            return (int) nLETemplateModel.LJLIL().LIZIZ();
        }
        return 0;
    }

    public final int al1() {
        CanvasConfig canvasConfigLIZ;
        if (!Yk1()) {
            TemplateModel templateModel = this.p;
            if (templateModel != null && (canvasConfigLIZ = templateModel.LIZ()) != null) {
                canvasConfigLIZ.LIZ();
                return (int) CanvasConfig.getWidthNative(canvasConfigLIZ.LIZ);
            }
            return 0;
        }
        NLETemplateModel nLETemplateModel = this.q;
        if (nLETemplateModel != null) {
            return (int) nLETemplateModel.LJLIL().LIZJ();
        }
        return 0;
    }

    public CutSameTemplateViewModel() {
        MutableLiveData<Pair<Boolean, Long>> mutableLiveData = new MutableLiveData<>();
        this.z = mutableLiveData;
        this.A = mutableLiveData;
        this.B = new MutableLiveData();
        this.C = new MutableLiveData();
        this.D = new MutableLiveData();
        MutableLiveData<ArrayList<EpTemplateWrapper>> mutableLiveData2 = new MutableLiveData<>();
        this.E = mutableLiveData2;
        this.F = mutableLiveData2;
        MutableLiveData<Pair<TemplateModel, Integer>> mutableLiveData3 = new MutableLiveData<>();
        this.G = mutableLiveData3;
        this.H = mutableLiveData3;
        MutableLiveData<Pair<NLETemplateModel, Integer>> mutableLiveData4 = new MutableLiveData<>();
        this.I = mutableLiveData4;
        this.f5121J = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.K = mutableLiveData5;
        this.L = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.M = mutableLiveData6;
        this.N = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this.f5122O = mutableLiveData7;
        this.P = mutableLiveData7;
        MutableLiveData<EpTemplateWrapper> mutableLiveData8 = new MutableLiveData<>();
        this.Q = mutableLiveData8;
        this.R = mutableLiveData8;
        this.S = new MutableLiveData();
        MutableLiveData<EpTemplateWrapper> mutableLiveData9 = new MutableLiveData<>();
        this.T = mutableLiveData9;
        this.U = mutableLiveData9;
        MutableLiveData<EpTemplateWrapper> mutableLiveData10 = new MutableLiveData<>();
        this.V = mutableLiveData10;
        this.W = mutableLiveData10;
    }

    public final void fl1(EpTemplateWrapper epTemplateWrapper) {
        this.Q.setValue(epTemplateWrapper);
    }

    public final int bl1(long j) {
        Iterator<EpTemplateWrapper> it = this.r.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().getId() == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public final void cl1(NLETemplateModel nLETemplateModel, int i) {
        if (nLETemplateModel == null) {
            return;
        }
        this.I.setValue(TuplesKt.to(nLETemplateModel, Integer.valueOf(i)));
    }

    public final void dl1(TemplateModel templateModel, int i) {
        if (templateModel == null) {
            return;
        }
        this.G.setValue(TuplesKt.to(templateModel, Integer.valueOf(i)));
    }

    public final void el1(final Context context, final C1377920lqt config) {
        final EpTemplateWrapper epTemplateWrapper;
        EpTemplate epTemplate;
        final TemplateResponseItem cutSameInfo;
        Intrinsics.checkNotNullParameter(config, "config");
        this.f5124t = true;
        if (this.s.isEmpty() || context == null || (epTemplate = (epTemplateWrapper = (EpTemplateWrapper) CollectionsKt___CollectionsKt.first((List) this.s)).getEpTemplate()) == null || (cutSameInfo = epTemplate.getMergedTemplateItem().getCutSameInfo()) == null) {
            return;
        }
        final boolean zBooleanValue = this.w.invoke(epTemplate).booleanValue();
        InterfaceC1378110lrC interfaceC1378110lrC = this.c;
        if (interfaceC1378110lrC != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preDownloadTemplate downloadTemplate: start,isNLE:");
            sb.append(zBooleanValue);
            interfaceC1378110lrC.i("CutSameAccess", StringBuilderCache.release(sb));
        }
        C765450Ttc.LIZ(context, zBooleanValue, cutSameInfo, new C1112660ex3() { // from class: cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel$preDownloadTemplate$1
            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onSuccess(TemplateModel templateModel) {
                super.onSuccess(templateModel);
                C1377930lqu c1377930lqu = this.LJ.x;
                if (c1377930lqu != null) {
                    c1377930lqu.LIZIZ(epTemplateWrapper.getId(), templateModel);
                }
            }

            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
            public final void onSuccess(NLETemplateModel nLETemplateModel) {
                super.onSuccess(nLETemplateModel);
                C1377930lqu c1377930lqu = this.LJ.x;
                if (c1377930lqu != null) {
                    c1377930lqu.LIZIZ(epTemplateWrapper.getId(), nLETemplateModel);
                }
            }

            @Override // X.C1112660ex3
            public final void LIZLLL(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
                InterfaceC1378110lrC interfaceC1378110lrC2 = this.LJ.c;
                if (interfaceC1378110lrC2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preDownloadTemplate success, id ");
                    sb2.append(epTemplateWrapper.getId());
                    sb2.append(", name ");
                    sb2.append(epTemplateWrapper.getTitle());
                    interfaceC1378110lrC2.i("CutSameAccess", StringBuilderCache.release(sb2));
                }
                this.LJ.s.remove(epTemplateWrapper);
                if (this.LJ.f5124t) {
                    this.LJ.el1(context, config);
                }
            }

            @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(int i, String str) {
                String templateUrl;
                InterfaceC1378110lrC interfaceC1378110lrC2 = this.LJ.c;
                if (interfaceC1378110lrC2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preDownloadTemplate downloadTemplate error, title:");
                    sb2.append(cutSameInfo.getTitle());
                    sb2.append(", url = ");
                    if (zBooleanValue) {
                        templateUrl = cutSameInfo.getNleTemplateUrl();
                    } else {
                        templateUrl = cutSameInfo.getTemplateUrl();
                    }
                    sb2.append(templateUrl);
                    sb2.append(", code = ");
                    sb2.append(i);
                    sb2.append(", message = ");
                    sb2.append(str);
                    interfaceC1378110lrC2.e(StringBuilderCache.release(sb2));
                }
                this.LJ.s.remove(epTemplateWrapper);
                if (this.LJ.f5124t) {
                    this.LJ.el1(context, config);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
            @Override // X.C1112660ex3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> r13, final java.util.ArrayList<com.ss.android.ugc.cut_ui.TextItem> r14) {
                /*
                    r12 = this;
                    cn.everphoto.template_panel.model.EpTemplateWrapper r0 = r4
                    java.util.List r4 = r0.getSegmentInfoS()
                    r8 = 0
                    if (r13 == 0) goto L27
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r2 = r13.iterator()
                L12:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L29
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    com.ss.android.ugc.cut_ui.MediaItem r0 = (com.ss.android.ugc.cut_ui.MediaItem) r0
                    boolean r0 = r0.c
                    if (r0 == 0) goto L12
                    r3.add(r1)
                    goto L12
                L27:
                    r0 = r8
                    goto L2d
                L29:
                    java.util.List r0 = kotlin.collections.CollectionsKt.toList(r3)
                L2d:
                    java.util.ArrayList r9 = X.C1149770fuu.LIZ(r4, r0)
                    if (r14 == 0) goto L59
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r2 = r14.iterator()
                L3c:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L53
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    com.ss.android.ugc.cut_ui.TextItem r0 = (com.ss.android.ugc.cut_ui.TextItem) r0
                    boolean r0 = r0.getMutable()
                    if (r0 == 0) goto L3c
                    r3.add(r1)
                    goto L3c
                L53:
                    java.util.ArrayList r10 = X.C567970M9g.LIZ(r3)
                    if (r10 != 0) goto L5e
                L59:
                    java.util.ArrayList r10 = new java.util.ArrayList
                    r10.<init>()
                L5e:
                    cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel r6 = r12.LJ
                    android.content.Context r5 = r5
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r1 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r1)
                    r3.<init>(r0)
                    java.util.Iterator r7 = r9.iterator()
                L71:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto L97
                    java.lang.Object r4 = r7.next()
                    com.ss.android.ugc.cut_ui.MediaItem r4 = (com.ss.android.ugc.cut_ui.MediaItem) r4
                    X.0lrE r2 = r6.b
                    if (r2 != 0) goto L87
                    java.lang.String r0 = "mediaHelper"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r2 = r8
                L87:
                    java.lang.String r0 = r4.l
                    boolean r0 = r2.LIZ(r5, r0)
                    r0 = r0 ^ 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r3.add(r0)
                    goto L71
                L97:
                    cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel r7 = r12.LJ
                    X.0lqu r2 = r7.x
                    if (r2 == 0) goto Lfe
                    android.content.Context r13 = r5
                    cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel$preDownloadTemplate$1$onPreSuccess$1 r6 = new cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel$preDownloadTemplate$1$onPreSuccess$1
                    cn.everphoto.template_panel.model.EpTemplateWrapper r8 = r4
                    boolean r11 = r3
                    r6.<init>()
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    X.C1097480eYZ.LIZ(r13)
                    kotlin.Lazy r0 = com.bytedance.ies.cutsame.prepare.MediaPrepareHelper.LIZ
                    java.util.ArrayList r5 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r1)
                    r5.<init>(r0)
                    java.util.Iterator r4 = r9.iterator()
                Lbf:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto Ld5
                    java.lang.Object r0 = r4.next()
                    com.ss.android.ugc.cut_ui.MediaItem r0 = (com.ss.android.ugc.cut_ui.MediaItem) r0
                    boolean r0 = r0.f
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r5.add(r0)
                    goto Lbf
                Ld5:
                    java.util.ArrayList r4 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r1)
                    r4.<init>(r0)
                    java.util.Iterator r1 = r9.iterator()
                Le2:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto Lf6
                    java.lang.Object r0 = r1.next()
                    com.ss.android.ugc.cut_ui.MediaItem r0 = (com.ss.android.ugc.cut_ui.MediaItem) r0
                    X.0ThD r0 = X.C757360TgZ.LIZ(r0)
                    r4.add(r0)
                    goto Le2
                Lf6:
                    X.0ThC r0 = new X.0ThC
                    r0.<init>()
                    com.bytedance.ies.cutsame.prepare.MediaPrepareHelper.LIZIZ(r13, r5, r3, r4, r0)
                Lfe:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel$preDownloadTemplate$1.LIZJ(java.util.ArrayList, java.util.ArrayList):void");
            }
        }, null, false, this.y);
    }
}
