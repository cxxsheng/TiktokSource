package com.bytedance.android.live.effect.sticker.viewmodel;

import X.AbstractC1432810nHQ;
import X.C06W0;
import X.C1431410nFA;
import X.C1432260nGX;
import X.C1621630sBy;
import X.InterfaceC1431290nEy;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTask;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelClickType;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelStatus;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelStatusBundleKey;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerAigcViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class StickerAigcViewModel extends AbstractC1432810nHQ {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final Lazy e;
    public final Lazy f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> h;
    public final MutableLiveData<Pair<Boolean, String>> i;
    public final MutableLiveData<C06W0> j;

    public final LiveEffectAigcTaskManager Zk1() {
        return (LiveEffectAigcTaskManager) this.e.getValue();
    }

    public final void bl1(List<String> list) {
        int i = 0;
        for (String str : list) {
            i++;
            ILiveEffectComposerManager iLiveEffectComposerManager = (ILiveEffectComposerManager) this.f.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amgOnly_live_bg_");
            sb.append(i);
            iLiveEffectComposerManager.LLLLZLLIL(StringBuilderCache.release(sb), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.String] */
    public final void cl1(final Sticker sticker) {
        Object objFirstOrNull;
        if (sticker != null && sticker.isAigcSticker()) {
            final long id = sticker.getId();
            Map mapEmptyMap = (Map) ((LinkedHashMap) Zk1().LJII(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(id)))).get(Long.valueOf(id));
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String keyWord = "";
            objectRef.element = "";
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            boolean z2 = false;
            for (AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask : mapEmptyMap.values()) {
                if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                    objectRef.element = aigcBackgroundImageGenerateTask.getKeyWord();
                    arrayList.clear();
                    Iterator<ImageModel> it = aigcBackgroundImageGenerateTask.getImageList().iterator();
                    while (it.hasNext()) {
                        List<String> urls = it.next().getUrls();
                        if (urls != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls)) != null) {
                            arrayList.add(objFirstOrNull);
                        }
                    }
                    z2 = true;
                } else if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.RUNNING.getValue()) {
                    keyWord = aigcBackgroundImageGenerateTask.getKeyWord();
                    z = true;
                }
            }
            if (this.d != LiveEffectScene.Preview) {
                if ((!arrayList.isEmpty()) && ((CharSequence) objectRef.element).length() > 0) {
                    bl1(Zk1().LJI(arrayList));
                    Zk1().LJIILJJIL(sticker, (String) objectRef.element, this.d.getPage());
                    return;
                }
                return;
            }
            this.g.setValue(Boolean.TRUE);
            if (z) {
                MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData = this.h;
                AigcTaskPanelStatus aigcTaskPanelStatus = AigcTaskPanelStatus.Running;
                Bundle bundle = new Bundle();
                bundle.putString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), keyWord);
                bundle.putBoolean(AigcTaskPanelStatusBundleKey.ShowAnimation.getKeyName(), false);
                mutableLiveData.setValue(new Pair<>(aigcTaskPanelStatus, bundle));
                return;
            }
            if (z2) {
                if (Zk1().LJIIIIZZ(sticker.getId())) {
                    bl1(Zk1().LJI(arrayList));
                    MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData2 = this.h;
                    AigcTaskPanelStatus aigcTaskPanelStatus2 = AigcTaskPanelStatus.Ready;
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean(AigcTaskPanelStatusBundleKey.CanApplyBackgroundImage.getKeyName(), true);
                    mutableLiveData2.setValue(new Pair<>(aigcTaskPanelStatus2, bundle2));
                    Zk1().LJIILJJIL(sticker, (String) objectRef.element, this.d.getPage());
                } else {
                    MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData3 = this.h;
                    AigcTaskPanelStatus aigcTaskPanelStatus3 = AigcTaskPanelStatus.Running;
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), (String) objectRef.element);
                    bundle3.putBoolean(AigcTaskPanelStatusBundleKey.ShowAnimation.getKeyName(), true);
                    mutableLiveData3.setValue(new Pair<>(aigcTaskPanelStatus3, bundle3));
                    Zk1().LJ(arrayList, new InterfaceC1431290nEy() { // from class: X.0nFC
                        @Override // X.InterfaceC1431290nEy
                        public final void LIZ(List<String> succeedPathList) {
                            MutableLiveData<Sticker> mutableLiveData4;
                            Sticker value;
                            Intrinsics.checkNotNullParameter(succeedPathList, "succeedPathList");
                            StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(this.LIZ.d, StickerRenderViewModel.class);
                            if (stickerRenderViewModel != null && (mutableLiveData4 = stickerRenderViewModel.g) != null && (value = mutableLiveData4.getValue()) != null && value.getId() == sticker.getId()) {
                                if (succeedPathList.isEmpty()) {
                                    MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData5 = this.LIZ.h;
                                    AigcTaskPanelStatus aigcTaskPanelStatus4 = AigcTaskPanelStatus.Done;
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), objectRef.element);
                                    mutableLiveData5.setValue(new Pair<>(aigcTaskPanelStatus4, bundle4));
                                    this.LIZ.i.setValue(new Pair<>(Boolean.TRUE, C1621630sBy.LJJIII(R.string.__res_0x7f1195bd)));
                                    return;
                                }
                                this.LIZ.bl1(succeedPathList);
                                MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData6 = this.LIZ.h;
                                AigcTaskPanelStatus aigcTaskPanelStatus5 = AigcTaskPanelStatus.Ready;
                                Bundle bundle5 = new Bundle();
                                bundle5.putBoolean(AigcTaskPanelStatusBundleKey.CanApplyBackgroundImage.getKeyName(), true);
                                mutableLiveData6.setValue(new Pair<>(aigcTaskPanelStatus5, bundle5));
                                this.LIZ.Zk1().LJIILJJIL(sticker, objectRef.element, this.LIZ.d.getPage());
                            }
                        }
                    });
                }
            } else {
                MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData4 = this.h;
                AigcTaskPanelStatus aigcTaskPanelStatus4 = AigcTaskPanelStatus.Ready;
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean(AigcTaskPanelStatusBundleKey.CanApplyBackgroundImage.getKeyName(), false);
                mutableLiveData4.setValue(new Pair<>(aigcTaskPanelStatus4, bundle4));
            }
            this.j.setValue(new C06W0() { // from class: X.0nFD
                @Override // X.C06W0
                public final void LIZIZ() {
                    InterfaceC1616790s4A<Unit> interfaceC1616790s4AZk1;
                    StickerDialogUIViewModel stickerDialogUIViewModel = (StickerDialogUIViewModel) C1431410nFA.LIZ(this.LIZ.d, StickerDialogUIViewModel.class);
                    if (stickerDialogUIViewModel != null && (interfaceC1616790s4AZk1 = stickerDialogUIViewModel.Zk1()) != null) {
                        interfaceC1616790s4AZk1.LIZ(Unit.INSTANCE);
                    }
                }

                @Override // X.C06W0
                public final void LIZ(String keyword) {
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    C1432260nGX.LIZJ(sticker, keyword, AigcTaskPanelClickType.ReSelectKeyword, this.LIZ.d.getPage());
                }

                @Override // X.C06W0
                public final void LIZLLL(AigcTaskPanelStatus status) {
                    String second;
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (status != AigcTaskPanelStatus.Running) {
                        MutableLiveData<Pair<Boolean, String>> mutableLiveData5 = this.LIZ.i;
                        Boolean bool = Boolean.FALSE;
                        Pair<Boolean, String> value = mutableLiveData5.getValue();
                        if (value == null || (second = value.getSecond()) == null) {
                            second = "";
                        }
                        mutableLiveData5.setValue(new Pair<>(bool, second));
                    }
                }

                @Override // X.C06W0
                public final void LIZJ(final String keyword, AigcTaskPanelClickType clickType) {
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Intrinsics.checkNotNullParameter(clickType, "clickType");
                    MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData5 = this.LIZ.h;
                    AigcTaskPanelStatus aigcTaskPanelStatus5 = AigcTaskPanelStatus.Running;
                    Bundle bundle5 = new Bundle();
                    bundle5.putString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), keyword);
                    bundle5.putBoolean(AigcTaskPanelStatusBundleKey.ShowAnimation.getKeyName(), true);
                    mutableLiveData5.setValue(new Pair<>(aigcTaskPanelStatus5, bundle5));
                    LiveEffectAigcTaskManager liveEffectAigcTaskManagerZk1 = this.LIZ.Zk1();
                    long j = id;
                    String modelPrompt = sticker.getAigcEffectInfo().getModelPrompt(keyword);
                    String modelReqKey = sticker.getAigcEffectInfo().getModelReqKey();
                    final StickerAigcViewModel stickerAigcViewModel = this.LIZ;
                    final Sticker sticker2 = sticker;
                    liveEffectAigcTaskManagerZk1.LIZLLL(j, keyword, modelPrompt, modelReqKey, new InterfaceC788350UpS() { // from class: X.0nF9
                        @Override // X.InterfaceC788350UpS
                        public final void onFail() {
                            stickerAigcViewModel.al1(sticker2, keyword, CollectionsKt__CollectionsKt.emptyList());
                        }

                        @Override // X.InterfaceC788350UpS
                        public final void LIZ(AigcBackgroundImageGenerateTask task) {
                            MutableLiveData<Sticker> mutableLiveData6;
                            Sticker value;
                            Intrinsics.checkNotNullParameter(task, "task");
                            StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(stickerAigcViewModel.d, StickerRenderViewModel.class);
                            if (stickerRenderViewModel != null && (mutableLiveData6 = stickerRenderViewModel.g) != null && (value = mutableLiveData6.getValue()) != null && value.getId() == sticker2.getId()) {
                                LiveEffectAigcTaskManager liveEffectAigcTaskManagerZk12 = stickerAigcViewModel.Zk1();
                                long taskID = task.getTaskID();
                                final StickerAigcViewModel stickerAigcViewModel2 = stickerAigcViewModel;
                                final Sticker sticker3 = sticker2;
                                final String str = keyword;
                                liveEffectAigcTaskManagerZk12.LIZ(taskID, new InterfaceC788330UpQ() { // from class: X.0nF6
                                    @Override // X.InterfaceC788330UpQ
                                    public final void LIZ(AigcBackgroundImageGenerateTask task2) {
                                        Object objFirstOrNull2;
                                        Intrinsics.checkNotNullParameter(task2, "task");
                                        if (task2.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                                            LiveEffectAigcTaskManager liveEffectAigcTaskManagerZk13 = stickerAigcViewModel2.Zk1();
                                            long taskID2 = task2.getTaskID();
                                            liveEffectAigcTaskManagerZk13.getClass();
                                            List list = (List) ((LinkedHashMap) liveEffectAigcTaskManagerZk13.LIZJ).get(Long.valueOf(taskID2));
                                            if (list != null) {
                                                list.remove(this);
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator<ImageModel> it2 = task2.getImageList().iterator();
                                            while (it2.hasNext()) {
                                                List<String> urls2 = it2.next().getUrls();
                                                if (urls2 != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls2)) != null) {
                                                    arrayList2.add(objFirstOrNull2);
                                                }
                                            }
                                            LiveEffectAigcTaskManager liveEffectAigcTaskManagerZk14 = stickerAigcViewModel2.Zk1();
                                            final StickerAigcViewModel stickerAigcViewModel3 = stickerAigcViewModel2;
                                            final Sticker sticker4 = sticker3;
                                            final String str2 = str;
                                            liveEffectAigcTaskManagerZk14.LJ(arrayList2, new InterfaceC1431290nEy() { // from class: X.0nF7
                                                @Override // X.InterfaceC1431290nEy
                                                public final void LIZ(List<String> succeedPathList) {
                                                    Intrinsics.checkNotNullParameter(succeedPathList, "succeedPathList");
                                                    stickerAigcViewModel3.al1(sticker4, str2, succeedPathList);
                                                }
                                            });
                                        }
                                    }
                                });
                            }
                        }
                    });
                    C1432260nGX.LIZJ(sticker, keyword, clickType, this.LIZ.d.getPage());
                }
            });
            return;
        }
        this.g.setValue(Boolean.FALSE);
    }

    public StickerAigcViewModel(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.c = type;
        this.d = scene;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 556));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 557));
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
    }

    public final void al1(Sticker sticker, String str, List<String> list) {
        MutableLiveData<Sticker> mutableLiveData;
        Sticker value;
        String strRelease;
        StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(this.d, StickerRenderViewModel.class);
        if (stickerRenderViewModel != null && (mutableLiveData = stickerRenderViewModel.g) != null && (value = mutableLiveData.getValue()) != null && value.getId() == sticker.getId()) {
            bl1(list);
            MutableLiveData<Pair<AigcTaskPanelStatus, Bundle>> mutableLiveData2 = this.h;
            AigcTaskPanelStatus aigcTaskPanelStatus = AigcTaskPanelStatus.Done;
            Bundle bundle = new Bundle();
            bundle.putString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), str);
            mutableLiveData2.setValue(new Pair<>(aigcTaskPanelStatus, bundle));
            MutableLiveData<Pair<Boolean, String>> mutableLiveData3 = this.i;
            Boolean bool = Boolean.TRUE;
            if (list.isEmpty()) {
                strRelease = C1621630sBy.LJJIII(R.string.__res_0x7f1195ba);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f1195bb));
                sb.append(list.size());
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f1195bc));
                strRelease = StringBuilderCache.release(sb);
            }
            mutableLiveData3.setValue(new Pair<>(bool, strRelease));
            if (!list.isEmpty()) {
                C1432260nGX.LJ(sticker, str, this.d.getPage());
            }
        }
    }
}
