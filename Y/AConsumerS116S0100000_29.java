package Y;

import X.AbstractC1354670lFO;
import X.AbstractC19900512mu;
import X.C033F;
import X.C0D8K;
import X.C0R23;
import X.C0R28;
import X.C0R60;
import X.C0R61;
import X.C0R7Z;
import X.C0S24;
import X.C0S6L;
import X.C0SPH;
import X.C0SYF;
import X.C0UI4;
import X.C1354340lEr;
import X.C1354410lEy;
import X.C1354620lFJ;
import X.C1354640lFL;
import X.C1354650lFM;
import X.C1355590lGs;
import X.C1355620lGv;
import X.C1357650lKC;
import X.C1359160lMd;
import X.C1359560lNH;
import X.C1359570lNI;
import X.C1359590lNK;
import X.C1359650lNQ;
import X.C1359730lNY;
import X.C1359830lNi;
import X.C1365140lWH;
import X.C1365150lWI;
import X.C1367150lZW;
import X.C1367280lZj;
import X.C1367540la9;
import X.C1367710laQ;
import X.C1367930lam;
import X.C1368230lbG;
import X.C1368240lbH;
import X.C1368250lbI;
import X.C1368260lbJ;
import X.C1368290lbM;
import X.C1368300lbN;
import X.C1368410lbY;
import X.C1368420lbZ;
import X.C1368780lc9;
import X.C1368800lcB;
import X.C1375450lmu;
import X.C1375690lnI;
import X.C1G59;
import X.C2274291DtI;
import X.C505910Jly;
import X.C718060RzN;
import X.C773940UHl;
import X.InterfaceC1354280lEl;
import X.InterfaceC1359470lN8;
import X.InterfaceC1359580lNJ;
import X.InterfaceC1367410lZw;
import X.InterfaceC1368210lbE;
import X.InterfaceC1369110lcg;
import X.InterfaceC568000M9j;
import X.InterfaceC699930RQu;
import X.InterfaceC713140RrR;
import X.InterfaceC718980S2b;
import X.InterfaceC741680SwN;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.View;
import android.widget.SeekBar;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView;
import com.bytedance.creativex.mediaimport.view.internal.IMediaSelectDragCloseView$Event;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelViewModel;
import com.bytedance.creativex.recorder.filter.panel.RecordFilterPanelScene;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.nle.editor_jni.NLEBranch;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import com.ss.android.ugc.aweme.filter.view.api.FilterCompareBtnEvent;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewActionType;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewRateChangeEvent;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterViewAndBoxCombiner;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.property.FilterAddShowTracker;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.TeenInfoStickerInstances;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelViewModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterScene;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterViewModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.infosticker.repository.api.InfoStickerState;
import com.ss.android.ugc.tools.infosticker.repository.api.ProviderStickerState;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewEventType;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewLoadState;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewPageType;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.android.ugc.tools.infosticker.view.internal.main.InfoStickerProviderEntranceView;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.repository.api.DownloadState;
import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AConsumerS116S0100000_29 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$101(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$102(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$103(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$104(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$108(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$109(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$110(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$111(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$112(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$115(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$121(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$122(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$123(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$124(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$125(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$126(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$127(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$128(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$129(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$130(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$131(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$132(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$137(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$138(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$139(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$140(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$141(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$142(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$143(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$144(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$148(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$149(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$150(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$151(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$152(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$153(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$154(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$155(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$156(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$157(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$159(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$160(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$183(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$190(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$191(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$192(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$31(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$34(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$38(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$65(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$66(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$73(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$78(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$79(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Function1) aConsumerS116S0100000_29.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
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
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
            case 123:
                accept$123(this, obj);
                break;
            case 124:
                accept$124(this, obj);
                break;
            case 125:
                accept$125(this, obj);
                break;
            case 126:
                accept$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                accept$127(this, obj);
                break;
            case 128:
                accept$128(this, obj);
                break;
            case 129:
                accept$129(this, obj);
                break;
            case 130:
                accept$130(this, obj);
                break;
            case 131:
                accept$131(this, obj);
                break;
            case 132:
                accept$132(this, obj);
                break;
            case 133:
                accept$133(this, obj);
                break;
            case 134:
                accept$134(this, obj);
                break;
            case 135:
                accept$135(this, obj);
                break;
            case 136:
                accept$136(this, obj);
                break;
            case 137:
                accept$137(this, obj);
                break;
            case 138:
                accept$138(this, obj);
                break;
            case 139:
                accept$139(this, obj);
                break;
            case 140:
                accept$140(this, obj);
                break;
            case 141:
                accept$141(this, obj);
                break;
            case 142:
                accept$142(this, obj);
                break;
            case 143:
                accept$143(this, obj);
                break;
            case 144:
                accept$144(this, obj);
                break;
            case 145:
                accept$145(this, obj);
                break;
            case 146:
                accept$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                accept$147(this, obj);
                break;
            case 148:
                accept$148(this, obj);
                break;
            case 149:
                accept$149(this, obj);
                break;
            case 150:
                accept$150(this, obj);
                break;
            case 151:
                accept$151(this, obj);
                break;
            case 152:
                accept$152(this, obj);
                break;
            case 153:
                accept$153(this, obj);
                break;
            case 154:
                accept$154(this, obj);
                break;
            case 155:
                accept$155(this, obj);
                break;
            case 156:
                accept$156(this, obj);
                break;
            case 157:
                accept$157(this, obj);
                break;
            case 158:
                accept$158(this, obj);
                break;
            case 159:
                accept$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                accept$160(this, obj);
                break;
            case 161:
                accept$161(this, obj);
                break;
            case 162:
                accept$162(this, obj);
                break;
            case 163:
                accept$163(this, obj);
                break;
            case 164:
                accept$164(this, obj);
                break;
            case 165:
                accept$165(this, obj);
                break;
            case 166:
                accept$166(this, obj);
                break;
            case 167:
                accept$167(this, obj);
                break;
            case 168:
                accept$168(this, obj);
                break;
            case 169:
                accept$169(this, obj);
                break;
            case 170:
                accept$170(this, obj);
                break;
            case 171:
                accept$171(this, obj);
                break;
            case 172:
                accept$172(this, obj);
                break;
            case 173:
                accept$173(this, obj);
                break;
            case 174:
                accept$174(this, obj);
                break;
            case 175:
                accept$175(this, obj);
                break;
            case 176:
                accept$176(this, obj);
                break;
            case 177:
                accept$177(this, obj);
                break;
            case 178:
                accept$178(this, obj);
                break;
            case 179:
                accept$179(this, obj);
                break;
            case 180:
                accept$180(this, obj);
                break;
            case 181:
                accept$181(this, obj);
                break;
            case 182:
                accept$182(this, obj);
                break;
            case 183:
                accept$183(this, obj);
                break;
            case 184:
                accept$184(this, obj);
                break;
            case 185:
                accept$185(this, obj);
                break;
            case 186:
                accept$186(this, obj);
                break;
            case 187:
                accept$187(this, obj);
                break;
            case 188:
                accept$188(this, obj);
                break;
            case 189:
                accept$189(this, obj);
                break;
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                accept$190(this, obj);
                break;
            case 191:
                accept$191(this, obj);
                break;
            case 192:
                accept$192(this, obj);
                break;
            case 193:
                accept$193(this, obj);
                break;
            case 194:
                accept$194(this, obj);
                break;
        }
    }

    public static final void accept$188(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
    }

    public static final void accept$3(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((Runnable) aConsumerS116S0100000_29.l0).run();
    }

    public static final void accept$5(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((ObservableEmitter) aConsumerS116S0100000_29.l0).onComplete();
    }

    public static final void accept$90(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1354650lFM) aConsumerS116S0100000_29.l0).al1();
    }

    public AConsumerS116S0100000_29(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$12(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        PreviewView previewView = (PreviewView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(obj);
        previewView.LJIILL.onNext(obj);
    }

    public static final void accept$13(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        AbstractC19900512mu abstractC19900512mu = (AbstractC19900512mu) obj;
        PreviewView previewView = (PreviewView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(abstractC19900512mu);
        previewView.onPreviewGestureEvent(abstractC19900512mu);
    }

    public static final void accept$14(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        AbstractC1354670lFO<InterfaceC568000M9j> abstractC1354670lFO = (AbstractC1354670lFO) obj;
        PreviewView previewView = (PreviewView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(abstractC1354670lFO);
        previewView.onPreviewMonitorEvent(abstractC1354670lFO);
    }

    public static final void accept$15(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        PreviewView previewView = (PreviewView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(obj);
        previewView.LJIILIIL.onNext(obj);
    }

    public static final void accept$162(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIJZLJL.onNext(TuplesKt.to(obj, Boolean.TRUE));
    }

    public static final void accept$163(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIJZLJL.onNext(TuplesKt.to(obj, Boolean.FALSE));
    }

    public static final void accept$164(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1359650lNQ c1359650lNQ = ((C1359590lNK) aConsumerS116S0100000_29.l0).LJIIIIZZ;
        if (c1359650lNQ != null) {
            c1359650lNQ.LIZLLL();
        }
    }

    public static final void accept$166(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZI.onNext(Unit.INSTANCE);
    }

    public static final void accept$170(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIII.onNext(TuplesKt.to(obj, Boolean.TRUE));
    }

    public static final void accept$171(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIII.onNext(TuplesKt.to(obj, Boolean.FALSE));
    }

    public static final void accept$173(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event = (IInfoStickerDragCloseView$Event) obj;
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(iInfoStickerDragCloseView$Event);
        c1359590lNK.onDragEvent(iInfoStickerDragCloseView$Event);
    }

    public static final void accept$179(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIII.onNext(TuplesKt.to(obj, Boolean.TRUE));
    }

    public static final void accept$18(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        IMediaSelectDragCloseView$Event iMediaSelectDragCloseView$Event = (IMediaSelectDragCloseView$Event) obj;
        MaterialSelectView materialSelectView = (MaterialSelectView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(iMediaSelectDragCloseView$Event);
        materialSelectView.onDragEvent(iMediaSelectDragCloseView$Event);
    }

    public static final void accept$180(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIII.onNext(TuplesKt.to(obj, Boolean.FALSE));
    }

    public static final void accept$186(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIJ.onNext(TuplesKt.to(obj, Boolean.TRUE));
    }

    public static final void accept$187(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIJ.onNext(TuplesKt.to(obj, Boolean.FALSE));
    }

    public static final void accept$19(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        MaterialSelectView materialSelectView = (MaterialSelectView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(obj);
        materialSelectView.LJIJI.onNext(obj);
    }

    public static final void accept$61(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        List<C1368230lbG> list = (List) obj;
        DefaultFilterRepository defaultFilterRepository = (DefaultFilterRepository) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(list);
        defaultFilterRepository.LJJIIJZLJL(list);
    }

    public static final void accept$64(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1368240lbH c1368240lbH = (C1368240lbH) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(obj);
        c1368240lbH.LJFF.setValue(obj);
    }

    public static final void accept$67(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterViewAndBoxCombiner filterViewAndBoxCombiner = (FilterViewAndBoxCombiner) aConsumerS116S0100000_29.l0;
        if (filterViewAndBoxCombiner.LJIIIIZZ == FilterViewAndBoxCombiner.State.FILTER_BOX_SHOW) {
            filterViewAndBoxCombiner.LIZLLL(FilterViewAndBoxCombiner.State.FILTER_VIEW_SHOW);
        }
    }

    public static final void accept$88(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112c36, ((C1359160lMd) aConsumerS116S0100000_29.l0).getContext());
    }

    public AConsumerS116S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$113(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Integer num = (Integer) obj;
        GenericEffectCategoryPagerView genericEffectCategoryPagerView = (GenericEffectCategoryPagerView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(num);
        genericEffectCategoryPagerView.h.onNext(Integer.valueOf(num.intValue()));
    }

    public static final void accept$114(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Integer num = (Integer) obj;
        StickerCategoryPagerView stickerCategoryPagerView = (StickerCategoryPagerView) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(num);
        stickerCategoryPagerView.i.onNext(Integer.valueOf(num.intValue()));
    }

    public static final void accept$134(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Integer num = (Integer) obj;
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(num);
        infiniFilterUIComponent.n.LJI(Integer.valueOf(num.intValue()));
    }

    public static final void accept$158(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C0D8K c0d8k = (C0D8K) obj;
        C1359650lNQ c1359650lNQ = (C1359650lNQ) aConsumerS116S0100000_29.l0;
        if (c1359650lNQ.LJFF) {
            c1359650lNQ.LJIILIIL = 0;
            c1359650lNQ.LJII((String) c0d8k.LIZ());
        }
    }

    public static final void accept$20(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean filterBean;
        FilterPanelViewModel filterPanelViewModelLLJJIJIIJIL = ((RecordFilterPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        C1359830lNi c1359830lNi = (C1359830lNi) ((C0D8K) obj).LIZ();
        if (c1359830lNi != null) {
            filterBean = c1359830lNi.LIZIZ;
        } else {
            filterBean = null;
        }
        FilterPanelViewModel.Zk1(filterPanelViewModelLLJJIJIIJIL, filterBean, false);
    }

    public static final void accept$21(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        RecordFilterPanelScene recordFilterPanelScene = (RecordFilterPanelScene) aConsumerS116S0100000_29.l0;
        new ALambdaS502S0200000_29(recordFilterPanelScene, (RecordFilterPanelScene) obj, (Tuple3<FilterViewRateChangeEvent, Integer, FilterBean>) 6).invoke(recordFilterPanelScene.f7487m.getValue());
    }

    public static final void accept$22(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object actionEvent) {
        FilterPanelViewModel filterPanelViewModelLLJJIJIIJIL = ((RecordFilterPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        Intrinsics.checkNotNull(actionEvent);
        filterPanelViewModelLLJJIJIIJIL.getClass();
        Intrinsics.checkNotNullParameter(actionEvent, "actionEvent");
        filterPanelViewModelLLJJIJIIJIL.f7486m.onNext(actionEvent);
    }

    public static final void accept$25(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterPanelViewModel filterPanelViewModelLLJJIJIIJIL = ((RecordFilterPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        filterPanelViewModelLLJJIJIIJIL.getClass();
        filterPanelViewModelLLJJIJIIJIL.setState(new ALambdaS913S0100000_29(C033F.LIZ, (Pair<Integer, String>) 45));
    }

    public static final void accept$26(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            RecordFilterPanelScene recordFilterPanelScene = (RecordFilterPanelScene) aConsumerS116S0100000_29.l0;
            new ALambdaS913S0100000_29(recordFilterPanelScene, 48).invoke(recordFilterPanelScene.f7487m.getValue());
        }
    }

    public static final void accept$70(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        View.OnClickListener onClickListener;
        C1367540la9 c1367540la9 = (C1367540la9) aConsumerS116S0100000_29.l0;
        if (obj == c1367540la9.LJ && (onClickListener = c1367540la9.LIZJ) != null) {
            View view = c1367540la9.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceView");
                view = null;
            }
            onClickListener.onClick(view);
        }
    }

    public static final void accept$71(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        if (obj == TransitionViewState.PRE_HIDE) {
            ((RecyclerView) aConsumerS116S0100000_29.l0).setItemAnimator(null);
        } else {
            if (obj != TransitionViewState.SHOWN) {
                return;
            }
            ((RecyclerView) aConsumerS116S0100000_29.l0).setItemAnimator(null);
        }
    }

    public static final void accept$74(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean filterBean = (FilterBean) obj;
        C1367280lZj c1367280lZj = (C1367280lZj) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(filterBean);
        c1367280lZj.getClass();
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        if (c1367280lZj.LJFF) {
            c1367280lZj.LJJIII(filterBean);
        }
    }

    public static final void accept$75(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean filterBean;
        C1367280lZj c1367280lZj = (C1367280lZj) aConsumerS116S0100000_29.l0;
        C1359830lNi c1359830lNi = (C1359830lNi) ((C0D8K) obj).LIZ();
        if (c1359830lNi != null && (filterBean = c1359830lNi.LIZIZ) != null) {
            c1367280lZj.LJJIII(filterBean);
        } else {
            c1367280lZj.getClass();
        }
    }

    public static final void accept$76(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean firstVisibleFilter = (FilterBean) obj;
        C1367280lZj c1367280lZj = (C1367280lZj) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(firstVisibleFilter);
        c1367280lZj.getClass();
        Intrinsics.checkNotNullParameter(firstVisibleFilter, "firstVisibleFilter");
        if (c1367280lZj.LJFF) {
            c1367280lZj.LJJIII(firstVisibleFilter);
        }
    }

    public static final void accept$86(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1359160lMd c1359160lMd = (C1359160lMd) aConsumerS116S0100000_29.l0;
        c1359160lMd.getClass();
        CreativeMonitorExperiment.LJII("prop_click", new AObjectS197S0200000_29(c1359160lMd, (Tuple3) obj, 1));
    }

    public static final void accept$87(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1375450lmu.LIZJ(((C1359160lMd) aConsumerS116S0100000_29.l0).getActivity()).Yk1().setValue(obj);
    }

    public static final void accept$89(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1354650lFM c1354650lFM = (C1354650lFM) aConsumerS116S0100000_29.l0;
        c1354650lFM.getClass();
        InfoStickerState infoStickerState = ((C1354640lFL) obj).LIZIZ.LIZ;
        if (infoStickerState == InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_SUCCESS) {
            c1354650lFM.al1();
        } else {
            if (infoStickerState != InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_FAILED) {
                return;
            }
            c1354650lFM.al1();
        }
    }

    public static final void accept$133(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        IFilterListViewSelectionViewModel.FilterSelectReason filterSelectReason;
        long jElapsedRealtime;
        boolean z;
        C1359830lNi c1359830lNi = (C1359830lNi) ((C0D8K) obj).LIZ();
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
        InterfaceC741680SwN interfaceC741680SwN = infiniFilterUIComponent.q;
        if (interfaceC741680SwN != null) {
            FilterBean filterBean = null;
            if (c1359830lNi != null) {
                filterSelectReason = c1359830lNi.LIZLLL;
            } else {
                filterSelectReason = null;
            }
            if (filterSelectReason == IFilterListViewSelectionViewModel.FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI) {
                C1G59.LJII(C718060RzN.LIZIZ, "adv-filter", "FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI");
                if (c1359830lNi != null) {
                    filterBean = c1359830lNi.LIZIZ;
                    jElapsedRealtime = c1359830lNi.LIZ;
                    z = c1359830lNi.LIZJ;
                } else {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    z = false;
                }
                infiniFilterUIComponent.Uy(interfaceC741680SwN, filterBean, jElapsedRealtime, z);
            }
        }
    }

    public static final void accept$168(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.BIND_DATA, StickerViewPageType.MAIN, null, null, null, 0, null, null, null, null, null, 0, (List) obj, null, 12284));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$169(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Tuple3 tuple3 = (Tuple3) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_CLICK, StickerViewPageType.MAIN, CollectionsKt__CollectionsJVMKt.listOf(tuple3.LIZ), null, null, 0, null, (Integer) tuple3.LIZIZ, (CommonDataState) tuple3.LIZJ, null, null, 0, null, null, 15992));
    }

    public static final void accept$174(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        EffectCategoryModel effectCategoryModel = (EffectCategoryModel) obj;
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        if (c1359590lNK.LIZLLL.LJFF) {
            ((Vibrator) c1359590lNK.LJIJI.getValue()).vibrate(6L);
        }
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.CATEGORY_CLICK, StickerViewPageType.MAIN, null, null, null, 0, effectCategoryModel, null, null, null, null, 0, null, null, 16316));
    }

    public static final void accept$175(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.DATA_VISIBLE, StickerViewPageType.EMOJI, (List) pair.getFirst(), null, null, ((Number) pair.getSecond()).intValue(), null, null, null, null, null, 0, null, null, 16344));
    }

    public static final void accept$177(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.BIND_DATA, StickerViewPageType.EMOJI, null, null, null, 0, null, null, null, null, null, 0, (List) obj, null, 12284));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$178(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Tuple3 tuple3 = (Tuple3) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_CLICK, StickerViewPageType.EMOJI, CollectionsKt__CollectionsJVMKt.listOf(tuple3.LIZ), null, null, 0, null, (Integer) tuple3.LIZIZ, (CommonDataState) tuple3.LIZJ, null, null, 0, null, null, 15992));
    }

    public static final void accept$181(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        c1359590lNK.LJ.getClass();
        c1359590lNK.LJJI.onNext(TuplesKt.to(first, Integer.valueOf(iIntValue)));
    }

    public static final void accept$184(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.DATA_VISIBLE, StickerViewPageType.PROVIDER, null, (List) pair.getFirst(), null, ((Number) pair.getSecond()).intValue(), null, null, null, null, null, 0, null, null, 16340));
    }

    public static final void accept$189(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.DATA_VISIBLE, StickerViewPageType.SEARCH, null, null, (List) pair.getFirst(), ((Number) pair.getSecond()).intValue(), null, null, null, null, null, 0, null, null, 16332));
    }

    public static final void accept$193(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1357650lKC c1357650lKC = (C1357650lKC) obj;
        DownloadState downloadState = c1357650lKC.LIZ;
        if (downloadState == DownloadState.SUCCESS || downloadState == DownloadState.FAILED) {
            AbstractCukaieDownloader abstractCukaieDownloader = (AbstractCukaieDownloader) aConsumerS116S0100000_29.l0;
            synchronized (abstractCukaieDownloader.LIZJ) {
            }
        }
        ((AbstractCukaieDownloader) aConsumerS116S0100000_29.l0).LIZIZ.onNext(c1357650lKC);
    }

    public static final void accept$23(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Boolean bool = (Boolean) obj;
        FilterPanelViewModel filterPanelViewModelLLJJIJIIJIL = ((RecordFilterPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        C0R23 c0r23Yk1 = filterPanelViewModelLLJJIJIIJIL.Yk1();
        if (c0r23Yk1 != null) {
            c0r23Yk1.zV("build_in", zBooleanValue);
        }
        filterPanelViewModelLLJJIJIIJIL.setState(new ALambdaS37S0010000_29(zBooleanValue, 0));
        if (zBooleanValue) {
            filterPanelViewModelLLJJIJIIJIL.setStateImmediate(AFLambdaS387S0000000_29.get$arr$(12));
        }
    }

    public static final void accept$58(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1368410lbY c1368410lbY = (C1368410lbY) obj;
        FilterDownloadState filterDownloadState = c1368410lbY.LIZ;
        if (filterDownloadState == FilterDownloadState.SUCCESS || filterDownloadState == FilterDownloadState.FAILED) {
            C1368420lbZ c1368420lbZ = (C1368420lbZ) aConsumerS116S0100000_29.l0;
            synchronized (c1368420lbZ.LJFF) {
                c1368420lbZ.LJFF.remove(Integer.valueOf(c1368410lbY.LIZIZ.LIZ));
            }
        }
        ((C1368420lbZ) aConsumerS116S0100000_29.l0).LJ.onNext(c1368410lbY);
    }

    public static final void accept$63(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1368250lbI c1368250lbI = (C1368250lbI) obj;
        C1368240lbH c1368240lbH = (C1368240lbH) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(c1368250lbI);
        c1368240lbH.LIZIZ.setValue(c1368250lbI.LIZ);
        c1368240lbH.LIZLLL.setValue(c1368250lbI.LIZJ);
        c1368240lbH.LJFF.setValue(c1368250lbI.LJ);
        c1368240lbH.LIZJ.setValue(c1368250lbI.LIZIZ);
        c1368240lbH.LJ.setValue(c1368250lbI.LIZLLL);
    }

    public static final void accept$68(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C0R28 c0r28 = (C0R28) obj;
        if (c0r28.LIZ == FilterViewActionType.FILTER_BOX_ENTRANCE_CLICK) {
            FilterViewAndBoxCombiner filterViewAndBoxCombiner = (FilterViewAndBoxCombiner) aConsumerS116S0100000_29.l0;
            if (filterViewAndBoxCombiner.LJIIIIZZ == FilterViewAndBoxCombiner.State.FILTER_VIEW_SHOW && filterViewAndBoxCombiner.LIZIZ != null) {
                Function0<Unit> function0 = filterViewAndBoxCombiner.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                } else {
                    filterViewAndBoxCombiner.LIZLLL(FilterViewAndBoxCombiner.State.FILTER_BOX_SHOW);
                }
            }
        }
        if (c0r28.LIZ == FilterViewActionType.OUTSIDE_TOUCH) {
            FilterViewAndBoxCombiner filterViewAndBoxCombiner2 = (FilterViewAndBoxCombiner) aConsumerS116S0100000_29.l0;
            if (filterViewAndBoxCombiner2.LJIIIIZZ == FilterViewAndBoxCombiner.State.FILTER_VIEW_SHOW) {
                filterViewAndBoxCombiner2.LIZLLL(FilterViewAndBoxCombiner.State.HIDE);
            }
        }
    }

    public static final void accept$118(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().Yk1((ProviderEffect) pair.getFirst());
        } else if (NetworkUtils.isNetworkAvailable(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext())) {
            DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11882b).show();
        } else {
            DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11891f).show();
        }
    }

    public static final void accept$135(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        int i;
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        IFilterEditor iFilterEditorLJIIIIZZ;
        InterfaceC741680SwN interfaceC741680SwN2;
        PackEditorRuntime editor2;
        IFilterEditor iFilterEditorLJIIIIZZ2;
        FilterCompareBtnEvent filterCompareBtnEvent = (FilterCompareBtnEvent) obj;
        ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).Bb0();
        if (filterCompareBtnEvent != null && (i = C0UI4.LIZ[filterCompareBtnEvent.ordinal()]) != -1) {
            if (i != 1) {
                if (i == 2) {
                    String strI0 = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).I0();
                    if (strI0 != null && (interfaceC741680SwN2 = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).q) != null && (editor2 = interfaceC741680SwN2.getEditor()) != null && (iFilterEditorLJIIIIZZ2 = editor2.LJIIIIZZ()) != null) {
                        iFilterEditorLJIIIIZZ2.LJJJJ(strI0, true);
                    }
                    InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                    infiniFilterUIComponent.getClass();
                    CreativeMonitorExperiment.LJII("filter_compare", new ALambdaS900S0100000_16(infiniFilterUIComponent, 1022));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            String strI02 = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).I0();
            if (strI02 == null || (interfaceC741680SwN = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).q) == null || (editor = interfaceC741680SwN.getEditor()) == null || (iFilterEditorLJIIIIZZ = editor.LJIIIIZZ()) == null) {
                return;
            }
            iFilterEditorLJIIIIZZ.LJJJJ(strI02, false);
        }
    }

    public static final void accept$145(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean filterBean;
        C1359830lNi c1359830lNi = (C1359830lNi) ((C0D8K) obj).LIZ();
        if (c1359830lNi != null) {
            filterBean = c1359830lNi.LIZIZ;
        } else {
            filterBean = null;
        }
        FilterBean filterBean2 = ((EditFilterScene) aConsumerS116S0100000_29.l0).f13828m;
        C1368260lbJ c1368260lbJ = DataFunctionsKt.LIZ;
        if (filterBean2 == null) {
            if (filterBean == null) {
                return;
            }
        } else if (filterBean != null && filterBean2.getId() == filterBean.getId()) {
            return;
        }
        C1367710laQ c1367710laQ = (C1367710laQ) ((EditFilterScene) aConsumerS116S0100000_29.l0).j.getValue();
        c1367710laQ.LJI = filterBean;
        c1367710laQ.LIZIZ.IJ0(filterBean, true, true, true);
        ((EditFilterScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().y81(filterBean, false, false, ((EditFilterScene) aConsumerS116S0100000_29.l0).getActivity());
        ((EditFilterScene) aConsumerS116S0100000_29.l0).f13828m = filterBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$146(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        boolean z;
        Tuple3 tuple3 = (Tuple3) obj;
        EditFilterViewModel editFilterViewModelLLJJIJIIJIL = ((EditFilterScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        FilterBean filterBean = (FilterBean) tuple3.LIZJ;
        int iIntValue = ((Number) tuple3.LIZIZ).intValue();
        boolean z2 = false;
        if (tuple3.LIZ == FilterViewRateChangeEvent.CHANGE_END) {
            z = true;
        } else {
            z = false;
        }
        editFilterViewModelLLJJIJIIJIL.getClass();
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        ((InterfaceC718980S2b) editFilterViewModelLLJJIJIIJIL.f.getValue()).LIZ(filterBean, iIntValue);
        editFilterViewModelLLJJIJIIJIL.Yk1().YB(new C0S24(z2, filterBean, z2, (String) null, 24));
        editFilterViewModelLLJJIJIIJIL.c.da1(C0S6L.LJI(filterBean, iIntValue, (InterfaceC713140RrR) editFilterViewModelLLJJIJIIJIL.g.getValue()), z);
    }

    public static final void accept$147(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        String name;
        C0R28 c0r28 = (C0R28) obj;
        int i = C0R60.LIZ[c0r28.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ((EditFilterScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().Yk1().nf0();
                        return;
                    }
                    return;
                }
                ((EditFilterScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().e9(false);
                return;
            }
            EditFilterViewModel editFilterViewModelLLJJIJIIJIL = ((EditFilterScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
            EffectCategoryResponse effectCategoryResponse = c0r28.LIZIZ;
            if (effectCategoryResponse == null || (name = effectCategoryResponse.getName()) == null) {
                name = "";
            }
            editFilterViewModelLLJJIJIIJIL.hl(name);
            return;
        }
        ((EditFilterScene) aConsumerS116S0100000_29.l0).hidePanel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$161(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Tuple3 tuple3 = (Tuple3) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_CLICK, StickerViewPageType.SEARCH, null, null, CollectionsKt__CollectionsJVMKt.listOf(tuple3.LIZ), 0, null, (Integer) tuple3.LIZIZ, (CommonDataState) tuple3.LIZJ, ((InterfaceC1359580lNJ) ((C1359590lNK) aConsumerS116S0100000_29.l0).LJIIZILJ.getValue()).i1(), null, 0, null, null, 15468));
    }

    public static final void accept$165(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        C1359730lNY c1359730lNY = c1359590lNK.LJI;
        if (c1359730lNY != null) {
            boolean z = !zBooleanValue;
            View view = c1359730lNY.LIZJ;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (!zBooleanValue) {
            c1359590lNK.LJ.getClass();
            c1359590lNK.LJIIJJI(zBooleanValue);
        }
        c1359590lNK.LJ.getClass();
        c1359590lNK.LJJII.onNext(TuplesKt.to(Boolean.valueOf(zBooleanValue), ((InterfaceC1359580lNJ) c1359590lNK.LJIIZILJ.getValue()).i1()));
    }

    public static final void accept$167(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.DATA_VISIBLE, StickerViewPageType.MAIN, null, null, null, ((Number) pair.getSecond()).intValue(), null, null, null, null, null, 0, null, null, 16348));
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        List<InfoStickerEffect> list = (List) pair.getFirst();
        if (!c1359590lNK.LJIJJLI && list != null && !list.isEmpty()) {
            InterfaceC1354280lEl interfaceC1354280lEl = c1359590lNK.LIZJ;
            if (interfaceC1354280lEl != null) {
                interfaceC1354280lEl.sM0(list);
            }
            c1359590lNK.LJIJJLI = true;
        }
    }

    public static final void accept$172(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        CommonDataState commonDataState = (CommonDataState) obj;
        if (commonDataState != null) {
            int i = C1354340lEr.LIZ[commonDataState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_LOAD, StickerViewPageType.MAIN, null, null, null, 0, null, null, null, null, null, 0, null, StickerViewLoadState.LOAD_FAIL, 8188));
                    return;
                }
                return;
            }
            ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_LOAD, StickerViewPageType.MAIN, null, null, null, 0, null, null, null, null, null, 0, null, StickerViewLoadState.LOAD_SUCCESS, 8188));
        }
    }

    public static final void accept$176(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1375690lnI c1375690lnI;
        Boolean bool = (Boolean) obj;
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC1354280lEl interfaceC1354280lEl = c1359590lNK.LIZJ;
        if (interfaceC1354280lEl != null) {
            interfaceC1354280lEl.hS0(zBooleanValue);
        }
        if (!zBooleanValue) {
            c1359590lNK.LJ.getClass();
            if (c1359590lNK.LIZLLL.LJI) {
                C1359650lNQ c1359650lNQ = c1359590lNK.LJIIIIZZ;
                if (c1359650lNQ != null) {
                    c1359650lNQ.LIZLLL();
                }
                C1359650lNQ c1359650lNQ2 = c1359590lNK.LJIIIIZZ;
                if (c1359650lNQ2 != null) {
                    c1359650lNQ2.LJ();
                }
            }
        }
        if (c1359590lNK.LIZLLL.LIZLLL && (c1375690lnI = c1359590lNK.LJIIIZ) != null) {
            c1375690lnI.LIZ(zBooleanValue);
        }
        c1359590lNK.LJJ.onNext(Boolean.valueOf(zBooleanValue));
    }

    public static final void accept$182(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        InfoStickerProviderEntranceView infoStickerProviderEntranceView;
        int i;
        Boolean bool = (Boolean) obj;
        C1359590lNK c1359590lNK = (C1359590lNK) aConsumerS116S0100000_29.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        C1359730lNY c1359730lNY = c1359590lNK.LJI;
        if (c1359730lNY != null) {
            boolean z = !zBooleanValue;
            View view = c1359730lNY.LIZJ;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (!zBooleanValue && (infoStickerProviderEntranceView = c1359590lNK.LJII) != null) {
            infoStickerProviderEntranceView.LIZ.setVisibility(8);
        }
        c1359590lNK.LJJIFFI.onNext(TuplesKt.to(Boolean.valueOf(zBooleanValue), ((InterfaceC1359470lN8) c1359590lNK.LJIILLIIL.getValue()).i1()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$185(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Tuple3 tuple3 = (Tuple3) obj;
        ((C1359590lNK) aConsumerS116S0100000_29.l0).LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_CLICK, StickerViewPageType.PROVIDER, null, CollectionsKt__CollectionsJVMKt.listOf(tuple3.LIZ), null, 0, null, (Integer) tuple3.LIZIZ, (CommonDataState) tuple3.LIZJ, ((InterfaceC1359470lN8) ((C1359590lNK) aConsumerS116S0100000_29.l0).LJIILLIIL.getValue()).i1(), null, 0, null, null, 15476));
    }

    public static final void accept$72(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1365150lWI filterInfoEvent = (C1365150lWI) obj;
        Intrinsics.checkNotNullParameter(filterInfoEvent, "filterInfoEvent");
        C1368230lbG c1368230lbG = filterInfoEvent.LIZIZ;
        List<? extends FilterBean> list = ((C1365140lWH) aConsumerS116S0100000_29.l0).c;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((FilterBean) obj2).getId() == c1368230lbG.LIZ) {
                    arrayList.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<FilterBean, FilterState> value = ((C1365140lWH) aConsumerS116S0100000_29.l0).b.getValue();
            if (value == null) {
                value = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(value);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), c1368230lbG.LIZIZ);
            }
            ((C1365140lWH) aConsumerS116S0100000_29.l0).b.setValue(linkedHashMap);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [M, com.ss.android.ugc.effectmanager.effect.model.ProviderEffect, java.lang.Object] */
    public static final void accept$91(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        MutableLiveData mutableLiveData = (MutableLiveData) aConsumerS116S0100000_29.l0;
        C1354620lFJ c1354620lFJ = (C1354620lFJ) obj;
        ?? r5 = c1354620lFJ.LIZ;
        C1355590lGs c1355590lGs = c1354620lFJ.LIZIZ;
        Integer num = c1354620lFJ.LIZJ;
        ProviderStickerState providerStickerState = c1355590lGs.LIZ;
        Exception exc = c1354620lFJ.LIZLLL;
        int i = C1354410lEy.LIZ[providerStickerState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    mutableLiveData.setValue(LiveDataWrapper.LIZ(LiveDataWrapper.STATUS.ERROR, exc));
                    return;
                }
                return;
            }
            mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, r5));
            return;
        }
        if (num != null) {
            LiveDataWrapper.STATUS status = LiveDataWrapper.STATUS.PROGRESS;
            int iIntValue = num.intValue();
            LiveDataWrapper liveDataWrapper = new LiveDataWrapper();
            liveDataWrapper.LIZIZ = status;
            liveDataWrapper.LIZ = r5;
            liveDataWrapper.LIZJ = iIntValue;
            mutableLiveData.setValue(liveDataWrapper);
            return;
        }
        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.LOADING, r5));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [M, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Object] */
    public static final void accept$92(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        MutableLiveData mutableLiveData = (MutableLiveData) aConsumerS116S0100000_29.l0;
        C1354640lFL c1354640lFL = (C1354640lFL) obj;
        ?? r5 = c1354640lFL.LIZ;
        C1355620lGv c1355620lGv = c1354640lFL.LIZIZ;
        Integer num = c1354640lFL.LIZJ;
        InfoStickerState infoStickerState = c1355620lGv.LIZ;
        Exception exc = c1354640lFL.LIZLLL;
        int i = C1354410lEy.LIZIZ[infoStickerState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    mutableLiveData.setValue(LiveDataWrapper.LIZ(LiveDataWrapper.STATUS.ERROR, exc));
                    return;
                }
                return;
            }
            mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, r5));
            return;
        }
        if (num != null) {
            LiveDataWrapper.STATUS status = LiveDataWrapper.STATUS.PROGRESS;
            int iIntValue = num.intValue();
            LiveDataWrapper liveDataWrapper = new LiveDataWrapper();
            liveDataWrapper.LIZIZ = status;
            liveDataWrapper.LIZ = r5;
            liveDataWrapper.LIZJ = iIntValue;
            mutableLiveData.setValue(liveDataWrapper);
            return;
        }
        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.LOADING, r5));
    }

    public static final void accept$116(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        InfoStickerEffect infoStickerEffect;
        List<InfoStickerEffect> list;
        InfoStickerEffect infoStickerEffect2;
        C1359570lNI c1359570lNI = (C1359570lNI) obj;
        int i = C1359560lNH.LIZIZ[c1359570lNI.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i == 4) {
                    ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).n = SystemClock.elapsedRealtime();
                    StickerViewPageType stickerViewPageType = c1359570lNI.LIZIZ;
                    if (stickerViewPageType != null) {
                        int i2 = C1359560lNH.LIZ[stickerViewPageType.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2 && (list = c1359570lNI.LIZJ) != null && (infoStickerEffect2 = (InfoStickerEffect) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJJ(infoStickerEffect2, StickerViewPageType.EMOJI);
                                return;
                            }
                            return;
                        }
                        List<InfoStickerEffect> list2 = c1359570lNI.LIZJ;
                        if (list2 == null || (infoStickerEffect = (InfoStickerEffect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
                            return;
                        }
                        ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJJ(infoStickerEffect, StickerViewPageType.MAIN);
                        return;
                    }
                    return;
                }
                return;
            }
            if (SystemClock.elapsedRealtime() - ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).n <= 1100) {
                return;
            }
            EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aConsumerS116S0100000_29.l0;
            Intrinsics.checkNotNull(c1359570lNI);
            if (Intrinsics.areEqual(editStickerPanelScene.e, "sticker") && c1359570lNI.LIZIZ == StickerViewPageType.EMOJI) {
                ((ArrayList) editStickerPanelScene.l).add(c1359570lNI);
                return;
            } else if (Intrinsics.areEqual(editStickerPanelScene.e, "emoji") && c1359570lNI.LIZIZ == StickerViewPageType.MAIN) {
                ((ArrayList) editStickerPanelScene.f12949m).add(c1359570lNI);
                return;
            } else {
                editStickerPanelScene.LLJJJIL(c1359570lNI);
                return;
            }
        }
        StickerViewPageType stickerViewPageType2 = StickerViewPageType.MAIN;
    }

    public static final void accept$117(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Integer source;
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            if (NetworkUtils.isNetworkAvailable(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext()) && (source = ((InfoStickerEffect) pair.getFirst()).getSource()) != null) {
                if (source.intValue() == 1) {
                    Effect effect = new Effect(((InfoStickerEffect) pair.getFirst()).getLoki_effect());
                    EditStickerPanelViewModel editStickerPanelViewModelLLJJIJIIJIL = ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
                    Intrinsics.checkNotNullExpressionValue(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).requireActivity(), "requireActivity(...)");
                    editStickerPanelViewModelLLJJIJIIJIL.getClass();
                    editStickerPanelViewModelLLJJIJIIJIL.setState(new ALambdaS154S1100000_29(effect, (String) null, 15));
                    TeenInfoStickerInstances.LIZ().LJIIL(effect);
                    return;
                }
                if (source.intValue() != 2) {
                    return;
                }
                ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().Yk1(new ProviderEffect(((InfoStickerEffect) pair.getFirst()).getSticker()));
                return;
            }
            return;
        }
        DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11891f).show();
    }

    public static final void accept$119(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            if (NetworkUtils.isNetworkAvailable(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext())) {
                Integer source = ((InfoStickerEffect) pair.getFirst()).getSource();
                if (source != null) {
                    if (source.intValue() == 1) {
                        Effect effect = new Effect(((InfoStickerEffect) pair.getFirst()).getLoki_effect());
                        EditStickerPanelViewModel editStickerPanelViewModelLLJJIJIIJIL = ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
                        Intrinsics.checkNotNullExpressionValue(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).requireActivity(), "requireActivity(...)");
                        editStickerPanelViewModelLLJJIJIIJIL.getClass();
                        editStickerPanelViewModelLLJJIJIIJIL.setState(new ALambdaS154S1100000_29(effect, (String) null, 15));
                        TeenInfoStickerInstances.LIZ().LJIIL(effect);
                        return;
                    }
                    if (source.intValue() != 2) {
                        return;
                    }
                    ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL().Yk1(new ProviderEffect(((InfoStickerEffect) pair.getFirst()).getSticker()));
                    return;
                }
                return;
            }
            DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11891f).show();
            return;
        }
        if (NetworkUtils.isNetworkAvailable(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext())) {
            DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11882b).show();
        } else {
            DmtToast.makeNegativeToast(((EditStickerPanelScene) aConsumerS116S0100000_29.l0).getSceneContext(), R.string.__res_0x7f11891f).show();
        }
    }

    public static final void accept$120(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        List<C1359570lNI> list;
        List<C1359570lNI> list2;
        Pair pair = (Pair) obj;
        pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).e = "emoji";
            }
        } else {
            ((EditStickerPanelScene) aConsumerS116S0100000_29.l0).e = "sticker";
        }
        EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aConsumerS116S0100000_29.l0;
        if (Intrinsics.areEqual(editStickerPanelScene.e, "emoji") && (list2 = editStickerPanelScene.l) != null && !((ArrayList) list2).isEmpty()) {
            Iterator it = ((ArrayList) editStickerPanelScene.l).iterator();
            while (it.hasNext()) {
                editStickerPanelScene.LLJJJIL((C1359570lNI) it.next());
            }
            ((ArrayList) editStickerPanelScene.l).clear();
            return;
        }
        if (Intrinsics.areEqual(editStickerPanelScene.e, "sticker") && (list = editStickerPanelScene.f12949m) != null && !((ArrayList) list).isEmpty()) {
            Iterator it2 = ((ArrayList) editStickerPanelScene.f12949m).iterator();
            while (it2.hasNext()) {
                editStickerPanelScene.LLJJJIL((C1359570lNI) it2.next());
            }
            ((ArrayList) editStickerPanelScene.f12949m).clear();
        }
    }

    public static final void accept$194(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        int iLIZJ;
        C1368230lbG c1368230lbG = ((C1365150lWI) obj).LIZIZ;
        FilterState filterState = c1368230lbG.LIZIZ;
        if (filterState == FilterState.FILTER_STATE_DOWNLOADING) {
            int iLIZJ2 = ((C1367150lZW) aConsumerS116S0100000_29.l0).LIZJ(c1368230lbG.LIZ);
            if (iLIZJ2 >= 0 && iLIZJ2 < ((C1367150lZW) aConsumerS116S0100000_29.l0).g.getItemCount()) {
                ((C1367150lZW) aConsumerS116S0100000_29.l0).g.notifyItemChanged(iLIZJ2);
                return;
            }
            return;
        }
        if (filterState == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
            int iLIZJ3 = ((C1367150lZW) aConsumerS116S0100000_29.l0).LIZJ(c1368230lbG.LIZ);
            if (iLIZJ3 >= 0 && iLIZJ3 < ((C1367150lZW) aConsumerS116S0100000_29.l0).g.getItemCount()) {
                ((C1367150lZW) aConsumerS116S0100000_29.l0).g.notifyItemChanged(iLIZJ3);
            }
            FilterBean filterBean = ((C1367150lZW) aConsumerS116S0100000_29.l0).l;
            if (filterBean == null || c1368230lbG.LIZ != filterBean.getId()) {
                return;
            }
            C1367150lZW c1367150lZW = (C1367150lZW) aConsumerS116S0100000_29.l0;
            C505910Jly.Zk1(c1367150lZW.e, c1367150lZW.l);
            ((C1367150lZW) aConsumerS116S0100000_29.l0).l = null;
            return;
        }
        if (filterState != FilterState.FILTER_STATE_DOWNLOAD_FAILED || (iLIZJ = ((C1367150lZW) aConsumerS116S0100000_29.l0).LIZJ(c1368230lbG.LIZ)) < 0 || iLIZJ >= ((C1367150lZW) aConsumerS116S0100000_29.l0).g.getItemCount()) {
            return;
        }
        ((C1367150lZW) aConsumerS116S0100000_29.l0).g.notifyItemChanged(iLIZJ);
    }

    public static final void accept$24(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C0R7Z c0r7zLJIIL;
        MutableLiveData mutableLiveDataLIZLLL;
        List list;
        C1368800lcB event = (C1368800lcB) obj;
        FilterPanelViewModel filterPanelViewModelLLJJIJIIJIL = ((RecordFilterPanelScene) aConsumerS116S0100000_29.l0).LLJJIJIIJIL();
        Intrinsics.checkNotNull(event);
        filterPanelViewModelLLJJIJIIJIL.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C773940UHl.LIZ[event.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                filterPanelViewModelLLJJIJIIJIL.setState(new ALambdaS913S0100000_29(C033F.LIZ, (Pair<Integer, String>) 45));
                filterPanelViewModelLLJJIJIIJIL.withState(new ALambdaS502S0200000_29(event, filterPanelViewModelLLJJIJIIJIL, 4));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC1368210lbE interfaceC1368210lbEInvoke = filterPanelViewModelLLJJIJIIJIL.b.invoke();
        Object obj2 = null;
        if (interfaceC1368210lbEInvoke != null && (c0r7zLJIIL = interfaceC1368210lbEInvoke.LJIIL()) != null && (mutableLiveDataLIZLLL = c0r7zLJIIL.LIZLLL()) != null && (list = (List) mutableLiveDataLIZLLL.getValue()) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C1368290lbM.LIZ((FilterBean) next, event.LIZIZ.LIZ)) {
                    obj2 = next;
                    break;
                }
            }
            FilterBean filterBean = (FilterBean) obj2;
            if (filterBean != null) {
                FilterPanelViewModel.Zk1(filterPanelViewModelLLJJIJIIJIL, filterBean, true);
                return;
            }
        }
        filterPanelViewModelLLJJIJIIJIL.setState(new ALambdaS913S0100000_29(TuplesKt.to(Integer.valueOf(event.LIZIZ.LIZ.LIZ), event.LIZIZ.LIZ.LIZLLL), (Pair<Integer, String>) 45));
    }

    public static final void accept$60(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        C1368300lbN c1368300lbN;
        List list = (List) obj;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viki filter, cache.size=");
        sb.append(list.size());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(list);
        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (pair != null && (c1368300lbN = (C1368300lbN) pair.getSecond()) != null) {
            DefaultFilterRepository defaultFilterRepository = (DefaultFilterRepository) aConsumerS116S0100000_29.l0;
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = new StringBuilder("viki filter, DefaultFilterRepository.connectFilterDataSources -> filterDataCache.asDataSource-> filterTable=");
            List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list2 = c1368300lbN.LIZ.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((EffectCategoryResponse) ((Pair) it.next()).getFirst()).getName());
            }
            sb2.append(arrayList);
            sb2.append(", filter.size=");
            sb2.append(c1368300lbN.LIZ.LIZ.size());
            interfaceC699930RQuLJFF2.d(sb2.toString());
            defaultFilterRepository.i.onNext(c1368300lbN.LIZ);
        }
    }

    public static final void accept$69(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        FilterBean filterBean;
        int iLJIIIZ;
        FilterView filterView = (FilterView) aConsumerS116S0100000_29.l0;
        C1359830lNi c1359830lNi = (C1359830lNi) ((C0D8K) obj).LIZ();
        InterfaceC1367410lZw interfaceC1367410lZw = null;
        if (c1359830lNi != null) {
            filterBean = c1359830lNi.LIZIZ;
        } else {
            filterBean = null;
        }
        filterView.LJIILJJIL = filterBean;
        boolean z = false;
        if (filterBean != null) {
            filterView.LJJIIZI(false);
        }
        FilterBean filterBean2 = filterView.LJIILJJIL;
        if (filterView.LJJ.LIZ) {
            if (filterBean2 != null) {
                InterfaceC1367410lZw interfaceC1367410lZw2 = filterView.LJI;
                if (interfaceC1367410lZw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
                    interfaceC1367410lZw2 = null;
                }
                if (filterView.LIZLLL.invoke().LIZ(filterBean2) == 0.0f) {
                    z = true;
                }
                interfaceC1367410lZw2.setVisibility(!z);
                InterfaceC1367410lZw interfaceC1367410lZw3 = filterView.LJI;
                if (interfaceC1367410lZw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
                    interfaceC1367410lZw3 = null;
                }
                if (interfaceC1367410lZw3.getVisibility()) {
                    InterfaceC1367410lZw interfaceC1367410lZw4 = filterView.LJI;
                    if (interfaceC1367410lZw4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
                    } else {
                        interfaceC1367410lZw = interfaceC1367410lZw4;
                    }
                    SeekBar seekBarLIZJ = interfaceC1367410lZw.LIZJ();
                    Function1<? super FilterBean, Integer> function1 = filterView.LJJIII;
                    if (function1 != null) {
                        Intrinsics.checkNotNull(function1);
                        Integer numInvoke = function1.invoke(filterBean2);
                        if (numInvoke == null) {
                            iLJIIIZ = C0SYF.LJIIIZ(filterView.LIZLLL.invoke(), filterBean2);
                        } else {
                            iLJIIIZ = numInvoke.intValue();
                        }
                    } else {
                        iLJIIIZ = C0SYF.LJIIIZ(filterView.LIZLLL.invoke(), filterBean2);
                    }
                    seekBarLIZJ.setProgress(iLJIIIZ);
                    if (seekBarLIZJ instanceof FilterBeautySeekBar) {
                        int iLJIIIIZZ = C0SYF.LJIIIIZZ(filterView.LIZLLL.invoke(), filterBean2);
                        FilterBeautySeekBar filterBeautySeekBar = (FilterBeautySeekBar) seekBarLIZJ;
                        if (iLJIIIIZZ == 0 || iLJIIIIZZ == 100) {
                            iLJIIIIZZ = -1;
                        }
                        filterBeautySeekBar.setDefaultDotProgress(iLJIIIIZZ);
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC1367410lZw interfaceC1367410lZw5 = filterView.LJI;
            if (interfaceC1367410lZw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
            } else {
                interfaceC1367410lZw = interfaceC1367410lZw5;
            }
            interfaceC1367410lZw.setVisibility(false);
        }
    }

    public static final void accept$136(AConsumerS116S0100000_29 aConsumerS116S0100000_29, Object obj) {
        String name;
        Object next;
        FilterBean filterBeanLJIIIIZZ;
        float fFloatValue;
        NLECommit nLECommitLIZLLL;
        C0R28 c0r28 = (C0R28) obj;
        switch (C0R61.LIZIZ[c0r28.LIZ.ordinal()]) {
            case 1:
                ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).hidePanel();
                return;
            case 2:
                InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                EffectCategoryResponse effectCategoryResponse = c0r28.LIZIZ;
                if (effectCategoryResponse == null || (name = effectCategoryResponse.getName()) == null) {
                    name = "";
                }
                infiniFilterUIComponent.getClass();
                CreativeMonitorExperiment.LJII("click_filter_tab", new ALambdaS141S1100000_16(infiniFilterUIComponent, name, 59));
                ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).Bb0();
                return;
            case 3:
                InfiniFilterUIComponent infiniFilterUIComponent2 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                InterfaceC741680SwN interfaceC741680SwN = infiniFilterUIComponent2.q;
                if (interfaceC741680SwN != null) {
                    infiniFilterUIComponent2.Bb0();
                    infiniFilterUIComponent2.W0(interfaceC741680SwN, null, SystemClock.elapsedRealtime(), true, Boolean.FALSE);
                }
                InfiniFilterUIComponent infiniFilterUIComponent3 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                infiniFilterUIComponent3.getClass();
                CreativeMonitorExperiment.LJII("filter_deleted", new ALambdaS900S0100000_16(infiniFilterUIComponent3, 1021));
                return;
            case 4:
                C1G59.LJII(C718060RzN.LIZIZ, "adv-filter", "FilterViewActionType.APPLY_TO_ALL_CLICK");
                InfiniFilterUIComponent infiniFilterUIComponent4 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                FilterBean filterBean = infiniFilterUIComponent4.s;
                if (filterBean == null) {
                    return;
                }
                Iterator<T> it = infiniFilterUIComponent4.Ae().LJJIJLIJ().iterator();
                while (it.hasNext()) {
                    infiniFilterUIComponent4.Uy((InterfaceC741680SwN) it.next(), filterBean, SystemClock.elapsedRealtime(), false);
                }
                int iIndexOf = infiniFilterUIComponent4.Ae().LJJIJLIJ().indexOf(infiniFilterUIComponent4.Q0().r5());
                if (iIndexOf < infiniFilterUIComponent4.Ae().LJJIJLIJ().size() - 1) {
                    infiniFilterUIComponent4.Q0().uN0(infiniFilterUIComponent4.Ae().LJJIJLIJ().get(iIndexOf + 1), "filter_apply_to_all");
                }
                if (iIndexOf <= 0) {
                    return;
                }
                int i = iIndexOf - 1;
                infiniFilterUIComponent4.Q0().uN0(infiniFilterUIComponent4.Ae().LJJIJLIJ().get(i), "filter_apply_to_all");
                infiniFilterUIComponent4.Ae().LJJIJLIJ().get(i);
                return;
            case 5:
                InfiniFilterUIComponent infiniFilterUIComponent5 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                if (!infiniFilterUIComponent5.a1(C1367930lam.LIZJ(infiniFilterUIComponent5.getState().LJI))) {
                    return;
                }
                int i2 = C0R61.LIZ[((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).getState().LJII.LJ.ordinal()];
                String uuid = null;
                if (i2 != 1) {
                    if (i2 == 2) {
                        InfiniFilterUIComponent infiniFilterUIComponent6 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                        infiniFilterUIComponent6.getClass();
                        CreativeMonitorExperiment.LJII("click_filter_segmented_entrance", new ALambdaS900S0100000_16(infiniFilterUIComponent6, 1020));
                        InfiniFilterUIComponent infiniFilterUIComponent7 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                        NLEBranch nLEBranchLJII = infiniFilterUIComponent7.Q0().r5().getEditor().LIZ.LJII();
                        if (nLEBranchLJII != null && (nLECommitLIZLLL = nLEBranchLJII.LIZLLL()) != null) {
                            uuid = nLECommitLIZLLL.getUUID();
                        }
                        infiniFilterUIComponent7.L = uuid;
                        InfiniFilterUIComponent infiniFilterUIComponent8 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                        FilterApplyMode filterApplyMode = FilterApplyMode.SEPARATE;
                        infiniFilterUIComponent8.getClass();
                        infiniFilterUIComponent8.setState(new ALambdaS913S0100000_29(filterApplyMode, 828));
                        C0SPH c0sphD0 = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).D0();
                        if (c0sphD0 != null) {
                            c0sphD0.XB0(ShowEditorFrom.FILTER_PANEL);
                        }
                        InfiniFilterUIComponent infiniFilterUIComponent9 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                        infiniFilterUIComponent9.setState(new ALambdaS913S0100000_29(infiniFilterUIComponent9.P0(filterApplyMode), 829));
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).Bb0();
                InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).Q0().r5();
                String strLJJIJIIJI = ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).Q0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
                Iterator<T> it2 = interfaceC741680SwNR5.getData().getFilterList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), strLJJIJIIJI)) {
                        }
                    } else {
                        next = null;
                    }
                }
                FilterModel filterModel = (FilterModel) next;
                if (filterModel != null && (filterBeanLJIIIIZZ = FilterExtKt.LJIIIIZZ(filterModel)) != null) {
                    InfiniFilterUIComponent infiniFilterUIComponent10 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                    Float filterIntensity = filterModel.getFilterIntensity();
                    if (filterIntensity != null) {
                        fFloatValue = filterIntensity.floatValue();
                    } else {
                        fFloatValue = 0.8f;
                    }
                    infiniFilterUIComponent10.Ik(interfaceC741680SwNR5, filterBeanLJIIIIZZ, fFloatValue);
                } else {
                    InfiniFilterUIComponent infiniFilterUIComponent11 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                    infiniFilterUIComponent11.getClass();
                    interfaceC741680SwNR5.getEditor().LJIIIIZZ().LLIIJI();
                    interfaceC741680SwNR5.getData().clearFilterList();
                    infiniFilterUIComponent11.G.setValue(Unit.INSTANCE);
                }
                InfiniFilterUIComponent infiniFilterUIComponent12 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                infiniFilterUIComponent12.getClass();
                CreativeMonitorExperiment.LJII("apply_video", new ALambdaS900S0100000_16(infiniFilterUIComponent12, 1018));
                InfiniFilterUIComponent infiniFilterUIComponent13 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                infiniFilterUIComponent13.K = true;
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniFilterUIComponent13), C2274291DtI.LJ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).getResources().getString(R.string.__res_0x7f114e43));
                return;
            case 6:
                ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).LLLIIIL();
                return;
            case 7:
                ((InfiniFilterUIComponent) aConsumerS116S0100000_29.l0).onCancel();
                return;
            case 8:
                InfiniFilterUIComponent infiniFilterUIComponent14 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                infiniFilterUIComponent14.I.setValue(FilterPanelTab.ADJUSTMENT);
                infiniFilterUIComponent14.setState(AFLambdaS387S0000000_29.get$arr$(315));
                InterfaceC1369110lcg interfaceC1369110lcgB0 = infiniFilterUIComponent14.B0();
                if (interfaceC1369110lcgB0 != null) {
                    interfaceC1369110lcgB0.HA(true, InfiniFilterApi.ShowPanelFrom.EDIT_PAGE);
                }
                infiniFilterUIComponent14.M = false;
                return;
            case 9:
                if (!FilterAddShowTracker.LIZ()) {
                    return;
                }
                InfiniFilterUIComponent infiniFilterUIComponent15 = (InfiniFilterUIComponent) aConsumerS116S0100000_29.l0;
                FilterBean filterBean2 = c0r28.LIZJ;
                infiniFilterUIComponent15.getClass();
                CreativeMonitorExperiment.LJII("show_filter", new ALambdaS489S0200000_16(infiniFilterUIComponent15, filterBean2, 361));
                return;
            default:
                return;
        }
    }

    public AConsumerS116S0100000_29(C1354650lFM c1354650lFM, Effect effect, int i) {
        this.$t = i;
        this.l0 = c1354650lFM;
    }
}
