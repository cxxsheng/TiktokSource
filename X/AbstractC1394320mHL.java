package X;

import X.AbstractC1394320mHL;
import X.C0GU1;
import X.C1392610mEa;
import X.C1393100mFN;
import X.C1393370mFo;
import X.C1393390mFq;
import X.C1394020mGr;
import X.C1395550mJK;
import X.C1814570xDA;
import X.InterfaceC1392940mF7;
import X.InterfaceC1393240mFb;
import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.xferrari.effect.api.IXQBeautyApi;
import com.bytedance.android.xferrari.effect.api.IXrPerformanceApi;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.settings.XrEffectConfigFetchImpl;
import com.bytedance.android.xr.performance.XrPerformanceApiImpl;
import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.bytedance.android.xrtc.host.alog.XrAlogImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyPanel;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import my.maya.sdk.xrtc.business.effect.XRBeautyPanel;

/* renamed from: X.0mHL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1394320mHL {
    public static final C1395550mJK LJIIJJI = new C1395550mJK();
    public static final String LJIIL = "XQBaseBeautyPanel";
    public static final int LJIILIIL = 10000;
    public final AppCompatActivity LIZ;
    public final ViewGroup LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final InterfaceC1815200xEB LJ;
    public InterfaceC1394370mHQ LJFF;
    public boolean LJI;
    public boolean LJII;
    public InternalBeautyPanel LJIIIIZZ;
    public final Lazy LJIIIZ;
    public BeautyCategory LJIIJ;

    public abstract void LIZIZ(C1393100mFN c1393100mFN);

    public int LIZJ() {
        return 0;
    }

    public abstract BeautyCategoryGender LIZLLL(int i);

    public abstract void LJ();

    public abstract AbstractC1394380mHR LJFF();

    public abstract void LJII(String str);

    public abstract void LJIIIIZZ(String str);

    public final void LIZ() {
        AbstractC1394380mHR abstractC1394380mHRLJFF = LJFF();
        abstractC1394380mHRLJFF.getClass();
        List list = CollectionsKt___CollectionsKt.toList(abstractC1394380mHRLJFF.LIZLLL(null).values());
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1394390mHS) obj).LIZLLL.length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C1394390mHS) it.next()).LIZLLL);
        }
        InterfaceC1394370mHQ interfaceC1394370mHQ = this.LJFF;
        if (interfaceC1394370mHQ != null) {
            interfaceC1394370mHQ.LIZIZ(list, CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final void LJI() {
        IXQBeautyApi iXQBeautyApiLIZJ;
        Context context;
        InterfaceC1392830mEw interfaceC1392830mEwLIZ;
        BeautyContext beautyContext = BeautyContext.INSTANCE;
        beautyContext.setContext(this.LIZ.getApplication());
        beautyContext.setIsInDouyinRegion(true);
        C1393390mFq c1393390mFq = (C1393390mFq) this.LJIIIZ.getValue();
        if (c1393390mFq != null) {
            SafeMutableLiveData<List<BeautyComposerInfo>> downloadedNodes = c1393390mFq.getDownloadedNodes();
            if (downloadedNodes != null) {
                final XRBeautyPanel xRBeautyPanel = (XRBeautyPanel) this;
                downloadedNodes.observe(this.LIZ, new Observer() { // from class: X.0mHM
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        InterfaceC1394370mHQ interfaceC1394370mHQ;
                        List list = (List) obj;
                        if (list != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(AbstractC1394320mHL.LJIIL);
                            sb.append(" # beautyManager Downloaded nodes change, size=");
                            sb.append(list.size());
                            C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb));
                            for (T t2 : list) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(AbstractC1394320mHL.LJIIL);
                                sb2.append(" # beautyManager Downloaded nodes change, observer composerInfo ");
                                sb2.append(t2);
                                C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb2));
                            }
                            if ((!list.isEmpty()) && (interfaceC1394370mHQ = xRBeautyPanel.LJFF) != null) {
                                interfaceC1394370mHQ.LJFF(list);
                            }
                        }
                    }
                });
            }
            SafeMutableLiveData<List<BeautyComposerInfo>> initComposerNodes = c1393390mFq.getInitComposerNodes();
            if (initComposerNodes != null) {
                final XRBeautyPanel xRBeautyPanel2 = (XRBeautyPanel) this;
                initComposerNodes.safeObserve(this.LIZ, new Observer() { // from class: X.0mHO
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        InterfaceC1394370mHQ interfaceC1394370mHQ;
                        List list = (List) obj;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((BeautyComposerInfo) it.next()).a);
                            }
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                it2.next();
                            }
                            if ((!arrayList.isEmpty()) && (interfaceC1394370mHQ = xRBeautyPanel2.LJFF) != null) {
                                interfaceC1394370mHQ.LJ(AbstractC1394320mHL.LJIILIIL, arrayList);
                            }
                        }
                    }
                });
            }
        }
        this.LJII = true;
        if (this.LJIIIIZZ == null) {
            C1393390mFq c1393390mFq2 = (C1393390mFq) this.LJIIIZ.getValue();
            if (c1393390mFq2 == null) {
                interfaceC1392830mEwLIZ = null;
            } else {
                final XRBeautyPanel xRBeautyPanel3 = (XRBeautyPanel) this;
                C1393340mFl c1393340mFl = new C1393340mFl(c1393390mFq2.LIZ, new C1393160mFT() { // from class: X.0mHN
                    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
                    public final void buryEnableBeautyCategory(boolean z) {
                    }

                    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
                    public final void LJI(ComposerBeauty composerBeauty) {
                        String effectId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IBeautyBuriedManager # buryResetBeautify effect_id=");
                        Effect effect = composerBeauty.getEffect();
                        String name = null;
                        if (effect != null) {
                            effectId = effect.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb.append(effectId);
                        sb.append(", \" +\n                        \"effect_name=");
                        Effect effect2 = composerBeauty.getEffect();
                        if (effect2 != null) {
                            name = effect2.getName();
                        }
                        sb.append(name);
                        StringBuilderCache.release(sb);
                    }

                    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
                    public final void LJIIIZ(ComposerBeauty composerBeauty) {
                        String effectId;
                        Effect effect;
                        Effect effect2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IBeautyBuriedManager # burySelectBeautify effect_id=");
                        String name = null;
                        if (composerBeauty != null && (effect2 = composerBeauty.getEffect()) != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb.append(effectId);
                        sb.append(", \" +\n                        \"effect_name=");
                        if (composerBeauty != null && (effect = composerBeauty.getEffect()) != null) {
                            name = effect.getName();
                        }
                        sb.append(name);
                        StringBuilderCache.release(sb);
                    }

                    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
                    public final void LIZ(BeautyCategory beautyCategory) {
                        String id;
                        String name;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IBeautyBuriedManager # buryClickBeautyCategory id=");
                        EffectCategoryResponse categoryResponse = beautyCategory.getCategoryResponse();
                        String name2 = null;
                        if (categoryResponse != null) {
                            id = categoryResponse.getId();
                        } else {
                            id = null;
                        }
                        sb.append(id);
                        sb.append(" name=");
                        EffectCategoryResponse categoryResponse2 = beautyCategory.getCategoryResponse();
                        if (categoryResponse2 != null) {
                            name2 = categoryResponse2.getName();
                        }
                        sb.append(name2);
                        StringBuilderCache.release(sb);
                        AbstractC1394320mHL abstractC1394320mHL = xRBeautyPanel3;
                        abstractC1394320mHL.LJIIJ = beautyCategory;
                        EffectCategoryResponse categoryResponse3 = beautyCategory.getCategoryResponse();
                        if (categoryResponse3 == null || (name = categoryResponse3.getName()) == null) {
                            name = "美颜";
                        }
                        abstractC1394320mHL.LJIIIIZZ(name);
                        InterfaceC1394370mHQ interfaceC1394370mHQ = xRBeautyPanel3.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.LIZ(beautyCategory);
                        }
                    }

                    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
                    public final void LJIIL(ComposerBeauty composerBeauty, String selectedCategoryName) {
                        String effectId;
                        Effect effect;
                        Effect effect2;
                        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IBeautyBuriedManager # buryClickBeautify effect_id=");
                        String name = null;
                        if (composerBeauty != null && (effect2 = composerBeauty.getEffect()) != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb.append(effectId);
                        sb.append(", effect_name=");
                        if (composerBeauty != null && (effect = composerBeauty.getEffect()) != null) {
                            name = effect.getName();
                        }
                        sb.append(name);
                        StringBuilderCache.release(sb);
                        if (composerBeauty != null) {
                            AbstractC1394320mHL abstractC1394320mHL = xRBeautyPanel3;
                            InterfaceC1394370mHQ interfaceC1394370mHQ = abstractC1394320mHL.LJFF;
                            if (interfaceC1394370mHQ != null) {
                                interfaceC1394370mHQ.LJI(composerBeauty);
                            }
                            abstractC1394320mHL.LJII(composerBeauty.getEffect().getName());
                        }
                    }
                }, new Function1<C1393100mFN, Unit>() { // from class: com.bytedance.android.xferrari.effect.impl.XQBaseBeautyPanel$init$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1393100mFN c1393100mFN) {
                        C1393100mFN it = c1393100mFN;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.this$0.LIZIZ(it);
                        return Unit.INSTANCE;
                    }
                });
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQBeautyApi.class, false);
                if (serviceFromMap != null) {
                    iXQBeautyApiLIZJ = (IXQBeautyApi) serviceFromMap;
                } else {
                    iXQBeautyApiLIZJ = XrEffectConfigFetchImpl.LIZJ();
                }
                if (iXQBeautyApiLIZJ == null || (context = iXQBeautyApiLIZJ.LIZ(this.LIZ)) == null) {
                    context = this.LIZ;
                }
                ViewGroup container = this.LIZIZ;
                InterfaceC1393770mGS interfaceC1393770mGS = new InterfaceC1393770mGS() { // from class: X.0mHP
                    @Override // X.InterfaceC1393770mGS
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
                        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
                        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                        return new int[0];
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void onDismiss() {
                        InterfaceC1394370mHQ interfaceC1394370mHQ = xRBeautyPanel3.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.LIZJ(false);
                        }
                        xRBeautyPanel3.LJI = false;
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void onShow() {
                        AbstractC1394320mHL abstractC1394320mHL = xRBeautyPanel3;
                        abstractC1394320mHL.LJI = true;
                        InterfaceC1394370mHQ interfaceC1394370mHQ = abstractC1394320mHL.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.LIZJ(true);
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void LJFF(List paths) {
                        Intrinsics.checkNotNullParameter(paths, "paths");
                        InterfaceC1394370mHQ interfaceC1394370mHQ = xRBeautyPanel3.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.LJFF(paths);
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void LJ(List oldPaths, List newPaths) {
                        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                        InterfaceC1394370mHQ interfaceC1394370mHQ = xRBeautyPanel3.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.LIZLLL(oldPaths, newPaths);
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void updateComposerNode(String path, String nodeTag, float f) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                        InterfaceC1394370mHQ interfaceC1394370mHQ = xRBeautyPanel3.LJFF;
                        if (interfaceC1394370mHQ != null) {
                            interfaceC1394370mHQ.updateComposerNode(path, nodeTag, f);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(container, "container");
                interfaceC1392830mEwLIZ = c1393340mFl.LIZ(context, container, interfaceC1393770mGS, false);
            }
            this.LJIIIIZZ = (InternalBeautyPanel) interfaceC1392830mEwLIZ;
        }
    }

    public AbstractC1394320mHL(XrAvCallActivity activity, ViewGroup panelViewGroup, String panel, int i, InterfaceC1815200xEB xqKeva) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panelViewGroup, "panelViewGroup");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(xqKeva, "xqKeva");
        this.LIZ = activity;
        this.LIZIZ = panelViewGroup;
        this.LIZJ = panel;
        this.LIZLLL = i;
        this.LJ = xqKeva;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new Function0<C1393390mFq>() { // from class: com.bytedance.android.xferrari.effect.impl.XQBaseBeautyPanel$beautyManager$2
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1393390mFq invoke() {
                InterfaceC1393240mFb interfaceC1393240mFb;
                final AbstractC1394320mHL abstractC1394320mHL = this.this$0;
                abstractC1394320mHL.getClass();
                StringBuilder sb = StringBuilderCache.get();
                String str = AbstractC1394320mHL.LJIIL;
                sb.append(str);
                sb.append(" # initBeautyManager, ab_group = ");
                sb.append(abstractC1394320mHL.LIZJ());
                C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb));
                BeautyCategoryGender beautyCategoryGenderLIZLLL = abstractC1394320mHL.LIZLLL(abstractC1394320mHL.LIZLLL);
                boolean z = true;
                BeautyFilterConfig beautyFilterConfig = new BeautyFilterConfig(abstractC1394320mHL.LIZJ(), "", true);
                beautyFilterConfig.setDefaultGender(beautyCategoryGenderLIZLLL);
                beautyFilterConfig.setULike2ComposerTagValueConvert(false);
                Keva keva = C1392610mEa.LIZ;
                C1392610mEa.LJ(beautyCategoryGenderLIZLLL.getFlag());
                C1394020mGr c1394020mGr = new C1394020mGr() { // from class: X.0mHK
                    @Override // X.InterfaceC1393400mFr
                    public final void LJI(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
                        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
                        Intrinsics.checkNotNullParameter(gender, "gender");
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final void LJIIIIZZ(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
                        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
                        Intrinsics.checkNotNullParameter(gender, "gender");
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final String LJIIIZ(BeautyCategoryGender gender) {
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        return null;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final String LJIIL(ComposerBeauty parentBeauty, BeautyCategoryGender gender) {
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
                        return null;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final String LJIILIIL(BeautyCategoryGender gender, String str2) {
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        return null;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final void LJIIZILJ(BeautyCategoryGender gender, String str2) {
                        Intrinsics.checkNotNullParameter(gender, "gender");
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final void saveDetectFemaleCount(int i2) {
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final int getDetectFemaleCount() {
                        abstractC1394320mHL.LJ();
                        return 0;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final List<BeautyCategory> getPanelDataFromLocal() {
                        Integer numValueOf;
                        List<BeautyCategory> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) abstractC1394320mHL.LJFF().LIZIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("XSBeautyPersistenceManager # getPanelDataFromLocal, size=");
                        if (mutableList != null) {
                            numValueOf = Integer.valueOf(mutableList.size());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb2));
                        if (mutableList.isEmpty()) {
                            return null;
                        }
                        return mutableList;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final void savePanelData2Local(List<BeautyCategory> list) {
                        Integer numValueOf;
                        abstractC1394320mHL.LJFF().LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("XSBeautyPersistenceManager # savePanelData2Local size=");
                        if (list != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(",hasTransferBeautyDataFromOldVersion=");
                        sb2.append(true);
                        StringBuilderCache.release(sb2);
                        if (list != null) {
                            AbstractC1394380mHR abstractC1394380mHRLJFF = abstractC1394320mHL.LJFF();
                            abstractC1394380mHRLJFF.getClass();
                            ((ArrayList) abstractC1394380mHRLJFF.LIZIZ).addAll(list);
                        }
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final float LJIILL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str2, float f) {
                        IXrPerformanceApi iXrPerformanceApiLIZJ;
                        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        AbstractC1394380mHR abstractC1394380mHRLJFF = abstractC1394320mHL.LJFF();
                        if (str2 == null) {
                            str2 = "no_tag";
                        }
                        float f2 = 100;
                        float fLIZJ = abstractC1394380mHRLJFF.LIZJ(composerBeauty, gender, str2, f / f2);
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrPerformanceApi.class, false);
                        if (serviceFromMap != null) {
                            iXrPerformanceApiLIZJ = (IXrPerformanceApi) serviceFromMap;
                        } else {
                            iXrPerformanceApiLIZJ = XrPerformanceApiImpl.LIZJ();
                        }
                        if (iXrPerformanceApiLIZJ != null) {
                            iXrPerformanceApiLIZJ.LIZ((int) (fLIZJ * f2), composerBeauty.getEffect().getName());
                        }
                        return fLIZJ * f2;
                    }

                    @Override // X.InterfaceC1393400mFr
                    public final void LJIILLIIL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str2, float f) {
                        String str3 = str2;
                        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        AbstractC1394380mHR abstractC1394380mHRLJFF = abstractC1394320mHL.LJFF();
                        if (str3 == null) {
                            str3 = "no_tag";
                        }
                        abstractC1394380mHRLJFF.getClass();
                        abstractC1394380mHRLJFF.LIZ(composerBeauty.getEffect().getEffectId(), composerBeauty.getEffect().getUnzipPath(), composerBeauty.getEffect().getResourceId(), composerBeauty.getEffect().getName(), AbstractC1394380mHR.LIZIZ(gender), str3, f / 100);
                    }
                };
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C1395550mJK c1395550mJK = AbstractC1394320mHL.LJIIJJI;
                Application application = abstractC1394320mHL.LIZ.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                c1395550mJK.getClass();
                T tLIZ = 0;
                C0GU1 c0gu1LIZ = C1395550mJK.LIZ(application, null);
                if (c0gu1LIZ != null) {
                    tLIZ = C1393370mFo.LIZ("xs", beautyFilterConfig, c1394020mGr, new ALambdaS860S0100000_29(c0gu1LIZ, 46));
                }
                objectRef.element = tLIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" # initBeautyPanel business, xr_gender=");
                sb2.append(abstractC1394320mHL.LIZLLL);
                sb2.append(", beautyCategoryGender=");
                sb2.append(beautyCategoryGenderLIZLLL);
                sb2.append(", isWomen=");
                if (abstractC1394320mHL.LIZLLL != 1) {
                    z = false;
                }
                sb2.append(z);
                C1814570xDA.LIZ("XQ_Toolline", StringBuilderCache.release(sb2));
                C1393390mFq c1393390mFq = (C1393390mFq) objectRef.element;
                if (c1393390mFq != null && (interfaceC1393240mFb = c1393390mFq.LIZ) != null) {
                    interfaceC1393240mFb.LJJJI(beautyCategoryGenderLIZLLL);
                }
                C1393390mFq c1393390mFq2 = (C1393390mFq) objectRef.element;
                if (c1393390mFq2 != null) {
                    c1393390mFq2.LIZ(abstractC1394320mHL.LIZJ, new InterfaceC1392940mF7() { // from class: X.0mHJ
                        @Override // X.InterfaceC1392940mF7
                        public final void onFail(Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(AbstractC1394320mHL.LJIIL);
                            sb3.append(" # initComposerData onFail panel=");
                            sb3.append(abstractC1394320mHL.LIZJ);
                            String content = StringBuilderCache.release(sb3);
                            Intrinsics.checkNotNullParameter(content, "content");
                            IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
                            if (iXQAlogApiLIZ != null) {
                                iXQAlogApiLIZ.LJIIIZ("XQ_Toolline", content, e, true);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x0132 A[SYNTHETIC] */
                        @Override // X.InterfaceC1392940mF7
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSuccess(java.util.List<com.ss.android.ugc.aweme.tools.beauty.BeautyCategory> r15) {
                            /*
                                Method dump skipped, instructions count: 314
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1394300mHJ.onSuccess(java.util.List):void");
                        }
                    });
                }
                return (C1393390mFq) objectRef.element;
            }
        });
    }
}
