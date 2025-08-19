package X;

import X.C0MDJ;
import X.C1740690vI0;
import Y.ACallableS421S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.aiart.AIArtEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.PaneViewCreator;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageAdapter;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.gif.GifEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.interactive.InteractiveEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.xmoji.XEmojiEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$initPageList$1;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observeOnConfigChanged$2;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$1;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$2;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$3;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelProxy$1;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$1;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$2;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$3;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$4;
import com.ss.android.ugc.aweme.emoji.experiment.ABMemoryFixExp;
import com.ss.android.ugc.aweme.emoji.experiment.IMDisableClonexEmoji;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveEmojiThreadOpt;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.searchemoji.GifSearchUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740780vI9 implements IEmojiChoosePanel {
    public final ViewGroup LIZ;
    public final EmojiChooseParams LIZIZ;
    public final int LIZJ;
    public final EmoticonPanelImpl LIZLLL;
    public final Set<InterfaceC1742080vKF> LJ;

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LIZ() {
        this.LIZLLL.LJI(true);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJ() {
        this.LIZLLL.LJI(false);
    }

    @Override // X.InterfaceC1733610v6a
    public final EmojiChooseParams LJIILIIL() {
        return this.LIZLLL.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final View getView() {
        return this.LIZLLL.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final AbsEmoticonPage LJIIJ() {
        EmoticonPanelVM emoticonPanelVM = this.LIZLLL.LJII;
        if (emoticonPanelVM != null) {
            return emoticonPanelVM.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJII() {
        AbsEmoticonPage<?> absEmoticonPageLIZ;
        EmoticonPanelVM emoticonPanelVM = this.LIZLLL.LJII;
        if (emoticonPanelVM != null && (absEmoticonPageLIZ = emoticonPanelVM.LIZ()) != null && (absEmoticonPageLIZ instanceof GifEmotionPage)) {
            ((GifEmotionPage) absEmoticonPageLIZ).LJJIJIIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LIZJ() {
        int iLIZLLL;
        ViewGroup.LayoutParams layoutParams;
        if (this.LIZJ == 2 && (iLIZLLL = PlatformAbility.LIZIZ.getAwemeComment().LIZLLL(this.LIZIZ.isLandscape)) > 0) {
            EmoticonPanelImpl emoticonPanelImpl = this.LIZLLL;
            View view = emoticonPanelImpl.LJFF;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = iLIZLLL;
            }
            View view2 = emoticonPanelImpl.LJFF;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void onResume() {
        List<AbsEmoticonPage<?>> listLJFF;
        EmoticonPanelImpl.PageManager pageManagerLIZIZ = this.LIZLLL.LIZIZ();
        if (pageManagerLIZIZ != null && (listLJFF = pageManagerLIZIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                ((AbsEmoticonPage) it.next()).LJJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final JSONObject LJIIJJI() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<AbsEmoticonPage<?>> listLJFF = this.LIZLLL.LIZIZ().LJFF();
        if (listLJFF != null) {
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                AbsEmoticonPage absEmoticonPage = (AbsEmoticonPage) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("resource_id", String.valueOf(absEmoticonPage.getResourceId()));
                jSONObject.put("emoji_type", absEmoticonPage.LIZIZ());
                jSONArray.put(jSONObject);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("list", jSONArray);
        return jSONObject2;
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void onDestroy() {
        Object objCreateFailure;
        Integer numValueOf;
        EmoticonPanelImpl emoticonPanelImpl = this.LIZLLL;
        emoticonPanelImpl.LIZLLL = true;
        EventBusWrapper.unregister(emoticonPanelImpl);
        try {
            CoroutineScopeKt.cancel$default(emoticonPanelImpl.LJI, null, 1, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.emo1.pa.emo21", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMLog.LIZLLL("EmoticonPanelImpl", "onDestroy-cancel", thM1869exceptionOrNullimpl);
        }
        EmoticonPanelImpl.PageManager pageManagerLIZIZ = emoticonPanelImpl.LIZIZ();
        if (pageManagerLIZIZ != null) {
            Iterator<T> it = pageManagerLIZIZ.LIZJ.getValue().iterator();
            while (it.hasNext()) {
                ((AbsEmoticonPage) it.next()).LJJI();
            }
            EmoticonSourceManager emoticonSourceManager = (EmoticonSourceManager) pageManagerLIZIZ.LJFF.getValue();
            if (emoticonSourceManager != null) {
                Iterator it2 = ((LinkedHashMap) emoticonSourceManager.LIZJ).entrySet().iterator();
                while (it2.hasNext()) {
                    ((AbstractC1740950vIQ) ((Map.Entry) it2.next()).getValue()).LJFF(C1742290vKa.LIZ);
                }
                ((LinkedHashMap) emoticonSourceManager.LIZJ).clear();
            }
            if (pageManagerLIZIZ.LIZIZ.isIMScene()) {
                ((ArrayList) C1740480vHf.LIZ).clear();
            }
            pageManagerLIZIZ.LIZLLL.clear();
            pageManagerLIZIZ.LIZJ.setValue(CollectionsKt__CollectionsKt.emptyList());
        }
        if (emoticonPanelImpl.LIZ.getCallerType() == 0) {
            EmojiServiceProxy.get().LJJIFFI();
            C1887140z6D.LIZ.LIZJ();
        }
        if (C1740790vIA.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1741080vId c1741080vId = C1740790vIA.LIZ;
            long j = jCurrentTimeMillis - c1741080vId.LIZIZ;
            if (j > 0) {
                c1741080vId.LIZLLL = j + c1741080vId.LIZLLL;
                c1741080vId.LJ++;
            }
        }
        C1741080vId c1741080vId2 = C1740790vIA.LIZ;
        if (c1741080vId2.LIZLLL > 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJIJJLI(c1741080vId2.LIZLLL, "duration");
            c1849320y7DLJI.LJIL(c1741080vId2.LJ, "times");
            EmojiChooseParams emojiChooseParams = c1741080vId2.LIZ;
            if (emojiChooseParams != null) {
                numValueOf = Integer.valueOf(emojiChooseParams.getCallerType());
            } else {
                numValueOf = null;
            }
            c1849320y7DLJI.LJI(numValueOf, "call_type");
            mobEvent.onEventV3("emoji_panel_show_time", c1849320y7DLJI.builder());
        }
        c1741080vId2.LIZ = null;
        c1741080vId2.LIZIZ = 0L;
        c1741080vId2.LIZJ = 0L;
        c1741080vId2.LIZLLL = 0L;
        c1741080vId2.LJ = 0;
        c1741080vId2.LJI.clear();
        c1741080vId2.LJII.clear();
        c1741080vId2.LJIIIIZZ.clear();
        c1741080vId2.LJFF = true;
        C1740790vIA.LIZIZ = 0;
        C1740790vIA.LIZJ = 0;
        C1740790vIA.LIZLLL = false;
        C1740790vIA.LJ = null;
        C1740790vIA.LJFF = false;
        EmoticonPanelImpl$observeOnConfigChanged$2 emoticonPanelImpl$observeOnConfigChanged$2 = emoticonPanelImpl.LJIILIIL;
        if (emoticonPanelImpl$observeOnConfigChanged$2 != null) {
            ((ArrayList) C1095040eUd.LIZ).remove(emoticonPanelImpl$observeOnConfigChanged$2);
        }
        if (emoticonPanelImpl.LIZ.enableVipEmojis) {
            EventCenter.unregisterJsEventSubscriber("subscription.addemojistore", emoticonPanelImpl.LJIILLIIL);
        }
        PanelPager panelPager = (PanelPager) emoticonPanelImpl.LJIIIZ.getValue();
        if (panelPager != null) {
            List pageList = CollectionsKt__CollectionsKt.emptyList();
            Intrinsics.checkNotNullParameter(pageList, "pageList");
            C1740250vHI c1740250vHILIZ = panelPager.LIZ();
            c1740250vHILIZ.getClass();
            ((ArrayList) c1740250vHILIZ.b).clear();
            ((ArrayList) c1740250vHILIZ.b).addAll(pageList);
            c1740250vHILIZ.notifyDataSetChanged();
        }
        EmoticonIndicator emoticonIndicator = (EmoticonIndicator) emoticonPanelImpl.LJIIJ.getValue();
        if (emoticonIndicator != null) {
            emoticonIndicator.LIZLLL().setData(CollectionsKt__CollectionsKt.emptyList());
            emoticonIndicator.LJI.setAdapter(null);
        }
        this.LJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJFF(boolean z) {
        this.LIZLLL.LJFF(z);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LIZLLL(InterfaceC1742080vKF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void registerTabChangeListener(InterfaceC1742080vKF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LIZIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        if (i > 0) {
            EmoticonPanelImpl emoticonPanelImpl = this.LIZLLL;
            View view = emoticonPanelImpl.LJFF;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = i;
            }
            View view2 = emoticonPanelImpl.LJFF;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJIIIZ(String targetKey) {
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        this.LIZLLL.LIZJ(new C1740830vIE((Integer) null, targetKey, (String) null, (Function1) null, 8));
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJIILJJIL(Function1<? super IEmojiType, Unit> block) {
        AbsEmoticonPage<?> absEmoticonPageLIZ;
        Intrinsics.checkNotNullParameter(block, "block");
        EmoticonPanelVM emoticonPanelVM = this.LIZLLL.LJII;
        if (emoticonPanelVM != null) {
            absEmoticonPageLIZ = emoticonPanelVM.LIZ();
        } else {
            absEmoticonPageLIZ = null;
        }
        block.invoke(absEmoticonPageLIZ);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void onInputTextChanged(boolean z) {
        EmoticonPanelVM emoticonPanelVM = this.LIZLLL.LJII;
        if (emoticonPanelVM != null) {
            emoticonPanelVM.LJIJJLI = z;
            emoticonPanelVM.LJIIL.tryEmit(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJIIL(int i, String str) {
        this.LIZLLL.LIZJ(new C1740830vIE(Integer.valueOf(i), (String) null, str, (Function1) null, 24));
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void landingToTargetTab(int i, Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZLLL.LIZJ(new C1740830vIE(Integer.valueOf(i), (String) null, (String) null, block, 12));
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJIIIIZZ(boolean z, boolean z2) {
        EmoticonPanelImpl emoticonPanelImpl = this.LIZLLL;
        if (emoticonPanelImpl.LJIIZILJ == z && emoticonPanelImpl.LJIJ == z2) {
            return;
        }
        emoticonPanelImpl.LJIIZILJ = z;
        emoticonPanelImpl.LJIJ = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPanelStateChanged() called with: isVisible = ");
        sb.append(z);
        sb.append(", showPanel = ");
        sb.append(z2);
        IMLog.LIZIZ("EmoticonPanelImpl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void panelChangeStart(boolean r9, com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams r10) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740780vI9.panelChangeStart(boolean, com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams):void");
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel
    public final void LJI(Integer num, String str, String str2) {
        this.LIZLLL.LIZJ(new C1740830vIE(true, str, (Function1) null, str2, num));
    }

    public C1740780vI9(int i, IBaseEmojiView inputApi, ViewGroup parent, EmojiChooseParams params) {
        MutableStateFlow<C1741070vIc> mutableStateFlow;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = parent;
        this.LIZIZ = params;
        this.LIZJ = i;
        this.LJ = new LinkedHashSet();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 || i == 5) {
                        params.panelHeight = -1;
                    }
                } else {
                    int keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
                    if (keyBoardHeightInPx > 0) {
                        params.panelHeight = keyBoardHeightInPx;
                    }
                }
            } else {
                params.isCommentChoosePanel = true;
                int iLIZLLL = PlatformAbility.LIZIZ.getAwemeComment().LIZLLL(params.isLandscape);
                if (iLIZLLL > 0) {
                    params.panelHeight = iLIZLLL;
                }
            }
        } else if (params.isBuildGifEmojis) {
            GifSearchUtils.LIZ();
        }
        final EmoticonPanelImpl emoticonPanelImpl = new EmoticonPanelImpl(params, inputApi, parent);
        this.LIZLLL = emoticonPanelImpl;
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        AbsEmoticonPage<?> absEmoticonPageLIZ = emoticonPanelImpl.LJII.LIZ();
        if (absEmoticonPageLIZ != null) {
            absEmoticonPageLIZ.LJJIIZ(false);
        }
        EmojiBusinessMobHelper.LIZIZ.clear();
        EmojiBusinessMobHelper.LIZIZ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EmoticonPanelImpl_init");
        AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0vI8
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r1v6, types: [com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observeOnConfigChanged$2, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                final boolean z;
                AbsEmoticonPage<?> absEmoticonPage;
                List<AbsEmoticonPage<?>> pageList;
                MutableSharedFlow<Boolean> mutableSharedFlow;
                Flow flowOnEach2;
                MutableSharedFlow<C1740430vHa> mutableSharedFlow2;
                Flow flowOnEach3;
                MutableStateFlow<C1741070vIc> mutableStateFlow2;
                Flow flowOnEach4;
                int iLJJI;
                int i2;
                AbstractC1740950vIQ abstractC1740950vIQ;
                T t2;
                PaneViewCreator paneViewCreator;
                PaneViewCreator paneViewCreator2;
                PaneViewCreator paneViewCreator3;
                int i3;
                String str;
                Object objFirstOrNull;
                Collection<AbsEmoticonPage<?>> collectionValues;
                Collection<AbsEmoticonPage<?>> collectionValues2;
                AbsEmoticonPage absEmoticonPage2;
                MutableStateFlow<List<AbsEmoticonPage<?>>> mutableStateFlow3;
                Flow flowDrop;
                Flow flowOnEach5;
                EmoticonPanelImpl emoticonPanelImpl2 = emoticonPanelImpl;
                if (emoticonPanelImpl2.LIZLLL) {
                    return;
                }
                if (emoticonPanelImpl2.LJIILL > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initPageList but panel already visible panelVisibleTimes=");
                    sb.append(emoticonPanelImpl.LJIILL);
                    IMLog.i(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("emoticonPageImpl init danmuEmojiEntrance=");
                sb2.append(emoticonPanelImpl.LIZ.showDanmuEmojiEntrance);
                IMLog.i("Mango_Danmu", StringBuilderCache.release(sb2));
                EmoticonPanelImpl emoticonPanelImpl3 = emoticonPanelImpl;
                EmoticonPanelImpl.PageManager pageManagerLIZIZ = emoticonPanelImpl3.LIZIZ();
                if (pageManagerLIZIZ != null && (mutableStateFlow3 = pageManagerLIZIZ.LIZJ) != null && (flowDrop = FlowKt.drop(mutableStateFlow3, 1)) != null && (flowOnEach5 = FlowKt.onEach(flowDrop, new EmoticonPanelImpl$initPageList$1(emoticonPanelImpl3, null))) != null) {
                    FlowKt.launchIn(flowOnEach5, emoticonPanelImpl3.LJI);
                }
                EmoticonPanelImpl.PageManager pageManagerLIZIZ2 = emoticonPanelImpl3.LIZIZ();
                if (pageManagerLIZIZ2 != null) {
                    ArrayList arrayList = new ArrayList();
                    if (pageManagerLIZIZ2.LIZIZ.isBuildAIEmojis) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new AIArtEmoticonPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("AI_EMOJI"))));
                    }
                    if (pageManagerLIZIZ2.LIZIZ.isBuildSmallEmojis) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new SmallEmotionPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("STICKER"))));
                    }
                    if (pageManagerLIZIZ2.LIZIZ.isBuildSelfEmojis) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new SelfEmotionPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("CUSTOM_STICKER_PAGE"))));
                    }
                    EmojiChooseParams emojiChooseParams = pageManagerLIZIZ2.LIZIZ;
                    if (emojiChooseParams.isBuildGifEmojis && !emojiChooseParams.isIMScene()) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new GifEmotionPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("TRENDING"))));
                    }
                    if (pageManagerLIZIZ2.LIZIZ.enableInteractiveEmoji) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("calculateInteractivePageOp,source=");
                        sb3.append("init");
                        IMLog.i("EmoticonPanelImpl", StringBuilderCache.release(sb3));
                        if (pageManagerLIZIZ2.LIZIZ.enableInteractiveEmoji) {
                            Map<String, AbsEmoticonPage<?>> map = pageManagerLIZIZ2.LIZLLL.get(8);
                            if (map != null && (collectionValues2 = map.values()) != null && (absEmoticonPage2 = (AbsEmoticonPage) CollectionsKt___CollectionsKt.firstOrNull(collectionValues2)) != null) {
                                if (absEmoticonPage2 instanceof InteractiveEmoticonPage) {
                                    ((C1740070vH0) absEmoticonPage2.LIZIZ).LJIILLIIL();
                                }
                            } else {
                                InteractiveEmoticonPage interactiveEmoticonPage = new InteractiveEmoticonPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("INTERACTIVE"));
                                ((C1740070vH0) interactiveEmoticonPage.LIZIZ).LJIILLIIL();
                                new Pair(interactiveEmoticonPage, 1);
                                arrayList.add(new C1741140vIj(1, interactiveEmoticonPage));
                            }
                        }
                    }
                    if (pageManagerLIZIZ2.LIZIZ.isBuildAudioEmoji) {
                        MutableStateFlow<C374270Ef8> mutableStateFlow4 = AudioEmojiSource.LJFF;
                        Map<String, AbsEmoticonPage<?>> map2 = pageManagerLIZIZ2.LIZLLL.get(24);
                        if (map2 != null && (collectionValues = map2.values()) != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(collectionValues);
                        } else {
                            objFirstOrNull = null;
                        }
                        if (mutableStateFlow4.getValue().LIZ) {
                            if (objFirstOrNull == null) {
                                arrayList.add(new C1741140vIj(1, new AudioEmoticonPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("AUDIO_EMOJI"))));
                            }
                        } else {
                            FlowKt.launchIn(FlowKt.onEach(mutableStateFlow4, new EmoticonPanelImpl$PageManager$registerAudioEmojiPage$2(pageManagerLIZIZ2, null)), pageManagerLIZIZ2.LIZ.LIZLLL);
                        }
                    }
                    if (pageManagerLIZIZ2.LIZIZ.isBuildCloneXEmoji && PlatformAbility.LIZIZ.getInteraction().LJFF() && ((Number) IMDisableClonexEmoji.LIZ.getValue()).intValue() != 1) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new AbsEmoticonPage<C1740300vHN>(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("AVATAR")) { // from class: X.0vHO
                            public FrameLayout LJJ;

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final int LJIIL() {
                                return R.layout.__res_0x7f0d0f8a;
                            }

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final int LJIIZILJ() {
                                return 30;
                            }

                            @Override // X.InterfaceC1741420vJB
                            public final int getSortType() {
                                return 9;
                            }

                            @Override // X.InterfaceC1741420vJB
                            public final C1741720vJf LJI() {
                                boolean z2;
                                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f112ac4);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                CloneXEmojiManager.a.getClass();
                                String value = CloneXEmojiManager.g.getValue();
                                if (value == null) {
                                    value = C1739920vGl.LIZ().LIZ.getString("key_clone_x_emoji_tab_icon_uri", "");
                                    Intrinsics.checkNotNullExpressionValue(value, "getCloneXTabIconUri(...)");
                                }
                                if (value.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    return new C1741720vJf(string, R.drawable.__res_0x7f081c07, "", null);
                                }
                                return new C1741720vJf(string, -1, value, null);
                            }

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final InterfaceC1740400vHX LJIIIZ(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                return new CloneXPageAdapter(context, this.LIZJ, (C1740300vHN) this.LIZIZ);
                            }

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final void LJJIIJ(String source) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                AbstractC1740450vHc abstractC1740450vHc = this.LIZIZ.LJFF.getValue().LIZ;
                                if (Intrinsics.areEqual(abstractC1740450vHc, C1740500vHh.LIZ)) {
                                    LJJIJIIJI(1, source);
                                } else if (Intrinsics.areEqual(abstractC1740450vHc, C1740510vHi.LIZ)) {
                                    LJJIJIIJI(2, source);
                                } else {
                                    super.LJJIIJ(source);
                                }
                            }

                            @Subscribe(threadMode = ThreadMode.MAIN)
                            public final void onAllowStatusChange(C1740550vHm event) {
                                List<Emoji> listLIZ;
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (!Intrinsics.areEqual(event.LIZ, this.LIZIZ.LIZJ.otherSecUid)) {
                                    return;
                                }
                                T t3 = this.LIZIZ;
                                C1740300vHN c1740300vHN = (C1740300vHN) t3;
                                C1740860vIH c1740860vIHLJIILLIIL = ((C1740300vHN) t3).LJIILLIIL();
                                if (c1740860vIHLJIILLIIL != null) {
                                    listLIZ = c1740860vIHLJIILLIIL.LIZ();
                                } else {
                                    listLIZ = null;
                                }
                                c1740300vHN.LJIIZILJ(listLIZ);
                            }

                            @Subscribe(threadMode = ThreadMode.MAIN)
                            public final void onVirtualAvatarGeneral(C1740760vI7 event) {
                                C1740880vIJ c1740880vIJ;
                                Intrinsics.checkNotNullParameter(event, "event");
                                C1740860vIH c1740860vIHLJIILLIIL = ((C1740300vHN) this.LIZIZ).LJIILLIIL();
                                if (c1740860vIHLJIILLIIL != null) {
                                    CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                                    String str2 = c1740860vIHLJIILLIIL.LIZ.otherSecUid;
                                    cloneXEmojiManager.getClass();
                                    if (str2 != null && str2.length() != 0) {
                                        C1740880vIJ c1740880vIJ2 = CloneXEmojiManager.k;
                                        if (c1740880vIJ2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                                            c1740880vIJ = null;
                                        } else {
                                            c1740880vIJ = c1740880vIJ2;
                                        }
                                        c1740880vIJ.LJFF(str2);
                                        if (c1740880vIJ2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                                            c1740880vIJ2 = null;
                                        }
                                        c1740880vIJ2.LJIIIIZZ(str2);
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(panelVM, new C1740300vHN(panelVM, abstractC1740950vIQ));
                                Intrinsics.checkNotNullParameter(panelVM, "panelVM");
                                ((C1740300vHN) this.LIZIZ).LJIIL = this;
                            }

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final void LJIJJ(View view, boolean z2) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                this.LJJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yzz);
                                super.LJIJJ(view, z2);
                            }

                            @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
                            public final void LJJIII(String source, C1739970vGq uiState) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                Intrinsics.checkNotNullParameter(uiState, "uiState");
                                FrameLayout frameLayout = this.LJJ;
                                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                                    frameLayout.setVisibility(8);
                                }
                                LJIJ(true, true);
                                InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
                                if (interfaceC1740400vHX != null) {
                                    interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
                                    RecyclerView recyclerView = this.LJI;
                                    Intrinsics.checkNotNull(recyclerView);
                                    interfaceC1740400vHX.LLILZ(recyclerView, false, false, LJIILL());
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public final void LJJIJIIJI(int i4, String str2) {
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                                C08TD c08td;
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                                String strLJIILIIL = LJIILIIL();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("renderErrorUI() called with: source = ");
                                sb4.append(str2);
                                IMLog.i(strLJIILIIL, StringBuilderCache.release(sb4));
                                FrameLayout frameLayout = this.LJJ;
                                if (frameLayout == null) {
                                    return;
                                }
                                C1740350vHS c1740350vHS = new C1740350vHS(i4, this.LIZJ);
                                boolean z2 = this.LIZJ.lightDarkMode;
                                Context context = frameLayout.getContext();
                                if (c1740350vHS.LIZIZ == 1) {
                                    Intrinsics.checkNotNull(context);
                                    C1740320vHP c1740320vHP = new C1740320vHP(context);
                                    c1740320vHP.setMobParams(c1740350vHS.LIZJ);
                                    C1740440vHb c1740440vHb = new C1740440vHb(context);
                                    if (!z2) {
                                        c1740440vHb.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
                                        c1740440vHb.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b87);
                                    } else {
                                        c1740440vHb.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
                                        IIMInternalService.Companion.getClass();
                                        if (C1844710xzm.LIZ().getExperimentService().LLIIII()) {
                                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = C1844710xzm.LIZ().getExperimentService().LLFZ();
                                        } else {
                                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0606fa);
                                        }
                                        c1740440vHb.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                                    }
                                    c1740320vHP.setViewColor(c1740440vHb);
                                    c08td = c1740320vHP;
                                } else {
                                    Intrinsics.checkNotNull(context);
                                    C08TD c08td2 = new C08TD(context);
                                    c08td2.setUid(c1740350vHS.LIZ.otherSecUid);
                                    C08TE c08te = new C08TE(context);
                                    if (!z2) {
                                        c08te.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
                                        c08te.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
                                        c08te.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060e8f);
                                        c08te.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b87);
                                    } else {
                                        c08te.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
                                        c08te.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
                                        c08te.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06002e);
                                        IIMInternalService.Companion.getClass();
                                        if (C1844710xzm.LIZ().getExperimentService().LLIIII()) {
                                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1844710xzm.LIZ().getExperimentService().LLFZ();
                                        } else {
                                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0606fa);
                                        }
                                        c08te.LIZLLL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                                    }
                                    c08td2.setViewColor(c08te);
                                    c08td = c08td2;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                                frameLayout.addView(c08td);
                                frameLayout.setVisibility(0);
                                View view = this.LJIIJJI;
                                if (view != null) {
                                    ViewExtensionKt.LJFF(view);
                                }
                                C1740240vHH c1740240vHH = this.LJFF;
                                if (c1740240vHH != null) {
                                    c1740240vHH.LIZ();
                                }
                            }
                        }));
                    }
                    arrayList.addAll(pageManagerLIZIZ2.LIZ());
                    if (C1737630vD4.LIZ(pageManagerLIZIZ2.LIZIZ) && pageManagerLIZIZ2.LIZIZ.isBuildXEmoji) {
                        arrayList.add(EmoticonPanelImpl.PageManager.LJI(new XEmojiEmoticonPage(pageManagerLIZIZ2.LIZ, pageManagerLIZIZ2.LJ("XMOJI"))));
                    }
                    pageManagerLIZIZ2.LIZIZ("init", arrayList);
                    EmoticonPanelVM emoticonPanelVM = pageManagerLIZIZ2.LIZ;
                    AbsEmoticonPage<?> absEmoticonPage3 = emoticonPanelVM.LJIILLIIL;
                    if (absEmoticonPage3 != null && (paneViewCreator3 = emoticonPanelVM.LJJI) != null) {
                        Context context = paneViewCreator3.LIZIZ;
                        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
                            int iLJIIL = absEmoticonPage3.LJIIL();
                            String strLJ = PaneViewCreator.LJ(iLJIIL);
                            if (strLJ == null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("preloadLandingPage not found viewTag return,layoutId=");
                                sb4.append(iLJIIL);
                                IMLog.e("PaneViewCreator", StringBuilderCache.release(sb4));
                            } else {
                                paneViewCreator3.LIZJ = absEmoticonPage3.LIZJ();
                                Nita nita = Nita.INSTANCE;
                                nita.getClass();
                                int iLIZIZ = Nita.LIZIZ(strLJ, iLJIIL, context);
                                if (iLIZIZ > 0) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("preloadLandingPage return, cachedCount=");
                                    sb5.append(iLIZIZ);
                                    sb5.append("，preloadPageKey=");
                                    sb5.append(paneViewCreator3.LIZJ);
                                    IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb5));
                                    i3 = 1;
                                } else {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("preloadLandingPage preload Page preloadPageKey=");
                                    sb6.append(paneViewCreator3.LIZJ);
                                    IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb6));
                                    C1672450tVw c1672450tVwLIZ = Nita.LIZ(nita, strLJ, null, NitaSchdulerType.IDEL, 2);
                                    c1672450tVwLIZ.b = (Activity) context;
                                    i3 = 1;
                                    c1672450tVwLIZ.c = 1;
                                    c1672450tVwLIZ.LIZIZ(iLJIIL);
                                    c1672450tVwLIZ.LIZ();
                                }
                                int iLJIILLIIL = absEmoticonPage3.LJIILLIIL();
                                if (iLJIILLIIL >= i3) {
                                    int iLJIIJJI = absEmoticonPage3.LJIIJJI();
                                    if (iLJIIJJI == R.layout.__res_0x7f0d0f7a) {
                                        str = "emoticon_panel_item_small";
                                    } else if (iLJIIJJI == R.layout.__res_0x7f0d0f73) {
                                        str = "emoticon_panel_item_big";
                                    } else if (iLJIIJJI == R.layout.__res_0x7f0d0f74) {
                                        str = "emoticon_panel_item_big_opt";
                                    } else {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("preloadLandingPage itemViewTAG is null");
                                        sb7.append((String) null);
                                        sb7.append(",itemLayoutId=");
                                        sb7.append(iLJIIJJI);
                                        IMLog.e("PaneViewCreator", StringBuilderCache.release(sb7));
                                    }
                                    int iLIZIZ2 = Nita.LIZIZ(strLJ, iLJIIJJI, context);
                                    if (iLIZIZ2 >= iLJIILLIIL) {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("preloadLandingPage return, itemCacheCount=");
                                        sb8.append(iLIZIZ2);
                                        sb8.append("，preloadPageKey=");
                                        sb8.append(paneViewCreator3.LIZJ);
                                        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb8));
                                    } else {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("preloadLandingPage preload items preloadPageKey=");
                                        sb9.append(paneViewCreator3.LIZJ);
                                        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb9));
                                        C1672450tVw c1672450tVwLIZ2 = Nita.LIZ(nita, str, null, NitaSchdulerType.IDEL, 2);
                                        c1672450tVwLIZ2.b = (Activity) context;
                                        c1672450tVwLIZ2.c = iLJIILLIIL;
                                        c1672450tVwLIZ2.LIZIZ(iLJIIJJI);
                                        c1672450tVwLIZ2.LIZ();
                                    }
                                }
                            }
                        } else {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("preloadLandingPage return, activity is illegal:");
                            sb10.append(context);
                            IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb10));
                        }
                    }
                    List<AbsEmoticonPage<?>> listLJFF = pageManagerLIZIZ2.LJFF();
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, CollectionsKt___CollectionsKt.indexOf((List<? extends AbsEmoticonPage<?>>) listLJFF, pageManagerLIZIZ2.LIZ.LJIILLIIL));
                    int i4 = iCoerceAtLeast - 1;
                    if (i4 >= 0 && i4 < listLJFF.size() && (paneViewCreator2 = pageManagerLIZIZ2.LIZ.LJJI) != null) {
                        paneViewCreator2.LJFF(listLJFF.get(i4));
                    }
                    z = true;
                    int i5 = iCoerceAtLeast + 1;
                    if (i5 >= 0 && i5 < listLJFF.size() && (paneViewCreator = pageManagerLIZIZ2.LIZ.LJJI) != null) {
                        paneViewCreator.LJFF(listLJFF.get(i5));
                    }
                    if (pageManagerLIZIZ2.LIZIZ.hasChatWallpaperSet) {
                        i2 = R.layout.__res_0x7f0d0f9a;
                    } else {
                        i2 = R.layout.__res_0x7f0d0f99;
                    }
                    PaneViewCreator paneViewCreator4 = pageManagerLIZIZ2.LIZ.LJJI;
                    if (paneViewCreator4 != null) {
                        paneViewCreator4.LJI(i2, 10, "emoticon_panel_indicator_item");
                    }
                    PaneViewCreator paneViewCreator5 = pageManagerLIZIZ2.LIZ.LJJI;
                    if (paneViewCreator5 != null) {
                        paneViewCreator5.LJI(R.layout.__res_0x7f0d0f7d, 2, "emoticon_panel_title_item");
                    }
                    EmoticonSourceManager emoticonSourceManager = (EmoticonSourceManager) pageManagerLIZIZ2.LJFF.getValue();
                    if (emoticonSourceManager != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (pageManagerLIZIZ2.LIZIZ.isBuildSelfEmojis) {
                            arrayList2.add("CUSTOM_STICKER_PAGE");
                        }
                        EmojiChooseParams emojiChooseParams2 = pageManagerLIZIZ2.LIZIZ;
                        if (emojiChooseParams2.isBuildGifEmojis && emojiChooseParams2.isIMScene()) {
                            arrayList2.add("TRENDING");
                        }
                        if (C1737630vD4.LIZ(pageManagerLIZIZ2.LIZIZ)) {
                            arrayList2.add("XMOJI");
                        }
                        if (pageManagerLIZIZ2.LIZIZ.enableShopEmoji) {
                            arrayList2.add("STORE");
                        }
                        AbsEmoticonPage<?> absEmoticonPage4 = pageManagerLIZIZ2.LIZ.LJIILLIIL;
                        if (absEmoticonPage4 != null && (t2 = absEmoticonPage4.LIZIZ) != 0) {
                            abstractC1740950vIQ = t2.LIZIZ;
                        } else {
                            abstractC1740950vIQ = null;
                        }
                        emoticonSourceManager.LIZIZ(arrayList2, false, abstractC1740950vIQ);
                    }
                    if (IMInternalProxy.get().getExperimentService().LJLLLLLL() && !IMInternalProxy.get().getExperimentService().isStorageSpaceSensitiveUser()) {
                        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
                        List listTake = CollectionsKt___CollectionsKt.take((Iterable) C1737250vCS.LIZIZ().getSecond(), 12);
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("DiskOpt 预加载互动表情图片 datasize = ");
                        sb11.append(listTake.size());
                        IMLog.LIZ(StringBuilderCache.release(sb11));
                        if (((Boolean) InteractiveEmojiThreadOpt.LIZ.getValue()).booleanValue()) {
                            Task.callInBackground(new ACallableS421S0100000_34(listTake, (List<AudioEmoji>) 10));
                        } else {
                            Iterator it = listTake.iterator();
                            while (it.hasNext()) {
                                IMInternalProxy.get().getUtilService().LJFF(((Emoji) it.next()).getStaticUrl(), Bitmap.Config.RGB_565);
                            }
                        }
                    }
                } else {
                    z = true;
                }
                EmoticonPanelVM emoticonPanelVM2 = emoticonPanelImpl3.LJII;
                if (emoticonPanelVM2 != null) {
                    absEmoticonPage = emoticonPanelVM2.LJIILLIIL;
                } else {
                    absEmoticonPage = null;
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("initPageList,landingPage=");
                sb12.append(absEmoticonPage);
                IMLog.i("EmoticonPanelImpl", StringBuilderCache.release(sb12));
                EmoticonPanelImpl.PageManager pageManagerLIZIZ3 = emoticonPanelImpl3.LIZIZ();
                if (pageManagerLIZIZ3 == null || (pageList = pageManagerLIZIZ3.LJFF()) == null) {
                    pageList = CollectionsKt__CollectionsKt.emptyList();
                }
                final PanelPager panelPager = (PanelPager) emoticonPanelImpl3.LJIIIZ.getValue();
                if (panelPager != null) {
                    if (emoticonPanelImpl3.LJIILL <= 0) {
                        z = false;
                    }
                    Intrinsics.checkNotNullParameter(pageList, "pageList");
                    if (!panelPager.LIZIZ.LIZIZ.isEnableEmojiTabLayout) {
                        panelPager.LIZLLL.setSwipeEnabled(false);
                    }
                    panelPager.LIZLLL.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0vIb
                        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i6) {
                            if (i6 != 0) {
                                if (i6 == 1) {
                                    panelPager.LJI = true;
                                    return;
                                }
                                return;
                            }
                            panelPager.LJI = false;
                        }

                        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i6) {
                            AbsEmoticonPage<?> absEmoticonPageLJJ = panelPager.LIZ().LJJ(i6);
                            PanelPager panelPager2 = panelPager;
                            AbsEmoticonPage<?> absEmoticonPage5 = panelPager2.LJ;
                            if (absEmoticonPage5 == absEmoticonPageLJJ && panelPager2.LJFF == i6) {
                                StringBuilder sb13 = StringBuilderCache.get();
                                sb13.append("onPageSelected,page already selected ");
                                sb13.append(absEmoticonPageLJJ);
                                IMLog.LIZIZ("PanelPager", StringBuilderCache.release(sb13));
                                return;
                            }
                            if (absEmoticonPage5 == absEmoticonPageLJJ && panelPager2.LJFF != i6) {
                                panelPager2.LJII = C1742030vKA.LIZIZ;
                            }
                            panelPager2.LIZJ(absEmoticonPageLJJ, i6);
                        }
                    });
                    panelPager.LIZIZ.LJIJJ = panelPager.LIZ.getMeasuredWidth();
                    C1740250vHI c1740250vHILIZ = panelPager.LIZ();
                    c1740250vHILIZ.getClass();
                    ((ArrayList) c1740250vHILIZ.b).clear();
                    ((ArrayList) c1740250vHILIZ.b).addAll(pageList);
                    panelPager.LIZLLL.setAdapter(panelPager.LIZ());
                    if (absEmoticonPage != null) {
                        iLJJI = panelPager.LIZ().LJJI(absEmoticonPage);
                    } else {
                        iLJJI = 0;
                    }
                    panelPager.LJII = new AbstractC1741400vJ9(z) { // from class: X.0vJs
                    };
                    panelPager.LIZLLL.setCurrentItem(iLJJI);
                    if (iLJJI == 0) {
                        panelPager.LIZJ(panelPager.LIZ().LJJ(0), 0);
                    }
                    panelPager.LJII = null;
                    FlowKt.launchIn(FlowKt.onEach(panelPager.LIZIZ.LJIILIIL, new PanelPager$observeEvent$1(panelPager, null)), panelPager.LIZJ);
                    FlowKt.launchIn(FlowKt.onEach(panelPager.LIZIZ.LJFF, new PanelPager$observeEvent$2(panelPager, null)), panelPager.LIZJ);
                    FlowKt.launchIn(FlowKt.onEach(panelPager.LIZIZ.LJI, new PanelPager$observeEvent$3(panelPager, null)), panelPager.LIZJ);
                    BuildersKt__Builders_commonKt.launch$default(panelPager.LIZJ, C0MDJ.LIZ, null, new PanelPager$observeEvent$4(panelPager, null), 2, null);
                }
                EmoticonIndicator emoticonIndicator = (EmoticonIndicator) emoticonPanelImpl3.LJIIJ.getValue();
                if (emoticonIndicator != null) {
                    emoticonIndicator.LJFF(pageList);
                }
                EmoticonPanelImpl emoticonPanelImpl4 = emoticonPanelImpl;
                EmoticonPanelVM emoticonPanelVM3 = emoticonPanelImpl4.LJII;
                if (emoticonPanelVM3 != null && (mutableStateFlow2 = emoticonPanelVM3.LJIIJJI) != null && (flowOnEach4 = FlowKt.onEach(mutableStateFlow2, new EmoticonPanelImpl$observePageEvent$1(emoticonPanelImpl4, null))) != null) {
                    FlowKt.launchIn(flowOnEach4, emoticonPanelImpl4.LJI);
                }
                EmoticonPanelVM emoticonPanelVM4 = emoticonPanelImpl4.LJII;
                if (emoticonPanelVM4 != null && (mutableSharedFlow2 = emoticonPanelVM4.LJII) != null && (flowOnEach3 = FlowKt.onEach(mutableSharedFlow2, new EmoticonPanelImpl$observePageEvent$2(emoticonPanelImpl4, null))) != null) {
                    FlowKt.launchIn(flowOnEach3, emoticonPanelImpl4.LJI);
                }
                EmoticonPanelVM emoticonPanelVM5 = emoticonPanelImpl4.LJII;
                if (emoticonPanelVM5 != null && (mutableSharedFlow = emoticonPanelVM5.LJIIIIZZ) != null && (flowOnEach2 = FlowKt.onEach(mutableSharedFlow, new EmoticonPanelImpl$observePageEvent$3(emoticonPanelImpl4, null))) != null) {
                    FlowKt.launchIn(flowOnEach2, emoticonPanelImpl4.LJI);
                }
                final EmoticonPanelImpl emoticonPanelImpl5 = emoticonPanelImpl;
                emoticonPanelImpl5.getClass();
                PlatformAbility.LIZIZ.getPad().executeOperationInPadMode(new ALambdaS865S0100000_34(emoticonPanelImpl5, 31));
                ?? r1 = new InterfaceC1740570vHo() { // from class: com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observeOnConfigChanged$2
                    @Override // X.InterfaceC1740570vHo
                    public final void LIZ(Configuration newConfig) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        if (C1740690vI0.LIZ()) {
                            EmoticonPanelImpl emoticonPanelImpl6 = emoticonPanelImpl5;
                            BuildersKt__Builders_commonKt.launch$default(emoticonPanelImpl6.LJI, C0MDJ.LIZ, null, new EmoticonPanelImpl$observeOnConfigChanged$2$onChanged$1(emoticonPanelImpl6, null), 2, null);
                        }
                    }
                };
                if (!((Boolean) ABMemoryFixExp.LIZ.getValue()).booleanValue() || C1740690vI0.LIZ()) {
                    ((ArrayList) C1095040eUd.LIZ).add(r1);
                }
                emoticonPanelImpl5.LJIILIIL = r1;
            }
        });
        if (1 == emoticonPanelImpl.LIZ.getCallerType() || emoticonPanelImpl.LIZ.enableShopEmoji) {
            EventBusWrapper.register(emoticonPanelImpl);
        }
        if (emoticonPanelImpl.LIZ.enableVipEmojis) {
            EventCenter.registerJsEventSubscriber("subscription.addemojistore", emoticonPanelImpl.LJIILLIIL);
        }
        EmoticonPanelVM emoticonPanelVM = emoticonPanelImpl.LJII;
        if (emoticonPanelVM != null && (mutableStateFlow = emoticonPanelVM.LJIIJJI) != null && (flowOnEach = FlowKt.onEach(mutableStateFlow, new EmoticonPanelProxy$1(this, null))) != null) {
            FlowKt.launchIn(flowOnEach, emoticonPanelImpl.LJI);
        }
    }
}
