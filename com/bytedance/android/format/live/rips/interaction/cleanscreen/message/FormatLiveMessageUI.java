package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import X.AbstractC1443570nYm;
import X.C0USQ;
import X.C1621630sBy;
import X.C19900912my;
import X.C1CYY;
import X.C1E12;
import X.C1E13;
import X.C1E1A;
import X.C1E1R;
import X.C1E23;
import X.C20548915Me;
import X.C2277311DyA;
import X.C2277361DyF;
import X.C2277931DzA;
import X.C2278361Dzr;
import X.C567050M5s;
import X.C837150Wly;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS136S0100000_49;
import Y.ASListenerS35S0100000_49;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageClipLayout;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.PanelState;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.ui.FormatLiveMessageRecyclerView;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatLiveMessageUI extends RipsUI<FormatLiveMessageLogic, C20548915Me> implements IFormatLiveMessageApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1E1R Companion;
    public String cacheMsgId;
    public boolean canExpand;
    public CompositeDisposable cd;
    public FormatLiveMessageTyper currentTyper;
    public final ArrayList<FormatLiveBaseMessage> data;
    public float endY;
    public final ReadOnlyProperty formatLiveComponentContentPlayerApi$delegate;
    public boolean hasReceiveFirstOpeningStream;
    public boolean isManualScrollUp;
    public SmoothLinearLayoutManager linearLayoutManager;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public ViewGroup mCollapseContainer;
    public int mCurrentHintCount;
    public boolean mEnableFocusWhenMove;
    public FormatLiveMessageClipLayout mExpandContainer;
    public C837150Wly mExpandHelper;
    public boolean mFirstScreenHasFull;
    public boolean mIsSmoothScroll;
    public int mLastViewedPosition;
    public ListScrollState mListScrollState;
    public C1E12 mLoadingHelper;
    public TextView mNewMessageCountView;
    public View mNewMessageHintView;
    public FormatLiveMessageRecyclerView mRecyclerView;
    public ViewGroup messageContainer;
    public C1E13 messageListAdapter;
    public boolean showOpeningMessage;
    public float startY;
    public final Map<String, C1E1A> typerMesageData;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b89;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final float getEndY() {
        return this.endY;
    }

    public final float getStartY() {
        return this.startY;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public void showOuterWelcome() {
        showOuterWelcomeInner();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class ListScrollState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ListScrollState[] $VALUES;
        public static final ListScrollState FOCUS;
        public static final ListScrollState NORMAL;

        public static EnumEntries<ListScrollState> getEntries() {
            return $ENTRIES;
        }

        public static ListScrollState[] values() {
            return (ListScrollState[]) $VALUES.clone();
        }

        static {
            ListScrollState listScrollState = new ListScrollState("NORMAL", 0);
            NORMAL = listScrollState;
            ListScrollState listScrollState2 = new ListScrollState("FOCUS", 1);
            FOCUS = listScrollState2;
            ListScrollState[] listScrollStateArr = {listScrollState, listScrollState2};
            $VALUES = listScrollStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(listScrollStateArr);
        }

        public static ListScrollState valueOf(String str) {
            return (ListScrollState) Enum.valueOf(ListScrollState.class, str);
        }

        public ListScrollState(String str, int i) {
        }
    }

    private final IFormatLiveComponentContentPlayerApi getFormatLiveComponentContentPlayerApi() {
        return (IFormatLiveComponentContentPlayerApi) this.formatLiveComponentContentPlayerApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void openningShowAsMessage() {
        IFormatLiveComponentContentPlayerApi formatLiveComponentContentPlayerApi = getFormatLiveComponentContentPlayerApi();
        if (formatLiveComponentContentPlayerApi != null) {
            formatLiveComponentContentPlayerApi.setOpeningChatView(new C1E23() { // from class: X.1E14
                public C1E1A LIZ;

                @Override // X.C1E23
                public final C1E26 LIZ() {
                    return null;
                }

                @Override // X.C1E23
                public final C1E26 LIZIZ() {
                    return null;
                }

                @Override // X.C1E23
                public final void LIZLLL(float f) {
                }

                @Override // X.C1E23
                public final C1E26 LJ() {
                    return null;
                }

                @Override // X.C1E23
                public final void LJFF() {
                }

                @Override // X.C1E23
                public final void LIZJ() {
                    C2277931DzA c2277931DzA;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
                    C1E1M c1e1m;
                    C1E1A c1e1a = this.LIZ;
                    if (c1e1a != null && (c1e1m = c1e1a.LJIILLIIL) != null) {
                        c1e1m.LIZIZ();
                    }
                    FormatLiveServiceLogic liveServiceLogic = this.LIZIZ.getLiveServiceLogic();
                    if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162204ZtHl1 = c2277931DzA.Hl1()) != null) {
                        interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
                    }
                }

                @Override // X.C1E23
                public final void setVisible(boolean z) {
                    this.LIZIZ.showOpeningMessage = z;
                }

                @Override // X.C1E23
                public final void LJI(String content) {
                    C1E1M c1e1m;
                    Intrinsics.checkNotNullParameter(content, "content");
                    if (content.length() != 0) {
                        FormatLiveMessageUI formatLiveMessageUI = this.LIZIZ;
                        if (formatLiveMessageUI.showOpeningMessage) {
                            if (!formatLiveMessageUI.hasReceiveFirstOpeningStream) {
                                formatLiveMessageUI.hasReceiveFirstOpeningStream = true;
                                C1E1A c1e1a = new C1E1A();
                                c1e1a.LJIILL = new SpannableString(content);
                                c1e1a.LIZ = new SpannableString(content);
                                c1e1a.LJ = false;
                                c1e1a.LJI = false;
                                c1e1a.LJIIJ = FormatLiveBaseMessage.MessageType.CHAT.getType();
                                c1e1a.LJIJJ = true;
                                this.LIZ = c1e1a;
                                this.LIZIZ.showMessage(c1e1a);
                                this.LIZIZ.logEnterTipShow();
                                return;
                            }
                            C1E1A c1e1a2 = this.LIZ;
                            if (c1e1a2 != null) {
                                c1e1a2.LIZ = new SpannableString(content);
                            }
                            C1E1A c1e1a3 = this.LIZ;
                            if (c1e1a3 != null) {
                                c1e1a3.LJIILL = new SpannableString(content);
                            }
                            C1E1A c1e1a4 = this.LIZ;
                            if (c1e1a4 == null || (c1e1m = c1e1a4.LJIILLIIL) == null) {
                                return;
                            }
                            c1e1m.LIZLLL(new SpannableString(content));
                        }
                    }
                }
            });
        }
    }

    public final C2277931DzA getFormatRoomContext() {
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null) {
            return liveServiceLogic.c;
        }
        return null;
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public int getMaxMessageWidth() {
        return getMyView().getWidth();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C20548915Me initialState() {
        return new C20548915Me(null, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
        C1E12 c1e12 = this.mLoadingHelper;
        if (c1e12 != null) {
            EventBusWrapper.unregister(c1e12);
            Disposable disposable = c1e12.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E1R] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveMessageUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveMessageUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveMessageUI.class, "formatLiveComponentContentPlayerApi", "getFormatLiveComponentContentPlayerApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveComponentContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1E1R
        };
    }

    private final void forceScrollToBottom() {
        int itemCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceScrollToBottom， mLastViewedPosition");
        sb.append(this.mLastViewedPosition);
        ALogger.d("FormatLiveMessageUI", StringBuilderCache.release(sb));
        this.mIsSmoothScroll = true;
        this.mListScrollState = ListScrollState.NORMAL;
        C1E13 c1e13 = this.messageListAdapter;
        if (c1e13 != null) {
            itemCount = c1e13.getItemCount();
        } else {
            itemCount = 0;
        }
        this.mLastViewedPosition = itemCount - 1;
        updateNewMessageHint(0, "toBottom");
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
        if (formatLiveMessageRecyclerView != null) {
            TimonTransmit.android_view_View_postDelayed(formatLiveMessageRecyclerView, new Runnable() { // from class: X.1E17
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FormatLiveMessageUI formatLiveMessageUI = this.a;
                    FormatLiveMessageRecyclerView formatLiveMessageRecyclerView2 = formatLiveMessageUI.mRecyclerView;
                    if (formatLiveMessageRecyclerView2 != null) {
                        formatLiveMessageRecyclerView2.smoothScrollToPosition(formatLiveMessageUI.mLastViewedPosition);
                    }
                }
            }, 100L);
        }
    }

    private final void getCacheMsgId() {
        String value;
        String str;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtEl1 = formatRoomContext.el1()) != null) {
            value = interfaceC1162204ZtEl1.getValue();
        } else {
            value = null;
        }
        C1E1A c1e1aLJ = C2278361Dzr.LJ(value);
        if (c1e1aLJ == null || (str = c1e1aLJ.LIZIZ) == null) {
            str = "";
        }
        this.cacheMsgId = str;
    }

    private final void showOuterWelcomeInner() {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtYl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1162204ZtYl1 = formatRoomContext.yl1()) == null || (value = interfaceC1162204ZtYl1.getValue()) == null) {
            value = "";
        }
        if (value.length() == 0) {
            return;
        }
        C1E1A c1e1a = new C1E1A();
        c1e1a.LIZ = new SpannableString(value);
        c1e1a.LJ = false;
        c1e1a.LJI = false;
        c1e1a.LJIIJ = FormatLiveBaseMessage.MessageType.CHAT.getType();
        showMessage(c1e1a);
    }

    private final void tryScrollToBottomWhenHintMax() {
        int itemCount;
        if (this.mCurrentHintCount >= 300) {
            this.mListScrollState = ListScrollState.NORMAL;
            int itemCount2 = 0;
            updateNewMessageHint(0, "overMax");
            SmoothLinearLayoutManager smoothLinearLayoutManager = this.linearLayoutManager;
            if (smoothLinearLayoutManager != null) {
                smoothLinearLayoutManager.LJIILLIIL(1.0f);
            }
            FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
            if (formatLiveMessageRecyclerView != null) {
                C1E13 c1e13 = this.messageListAdapter;
                if (c1e13 != null) {
                    itemCount = c1e13.getItemCount();
                } else {
                    itemCount = 0;
                }
                formatLiveMessageRecyclerView.smoothScrollToPosition(itemCount - 1);
            }
            C1E13 c1e132 = this.messageListAdapter;
            if (c1e132 != null) {
                itemCount2 = c1e132.getItemCount();
            }
            this.mLastViewedPosition = itemCount2 - 1;
        }
    }

    public final void interruptTyper() {
        String str;
        C1E1A c1e1a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interrupTyper ");
        FormatLiveMessageTyper formatLiveMessageTyper = this.currentTyper;
        if (formatLiveMessageTyper != null && (c1e1a = formatLiveMessageTyper.LIZIZ) != null) {
            str = c1e1a.LJIIL;
        } else {
            str = null;
        }
        sb.append(str);
        ALogger.d("FormatLiveMessageUI", StringBuilderCache.release(sb));
        FormatLiveMessageTyper formatLiveMessageTyper2 = this.currentTyper;
        if (formatLiveMessageTyper2 != null) {
            formatLiveMessageTyper2.LIZIZ();
        }
        EventBusWrapper.post(new C0USQ(true));
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public Pair<Integer, Integer> readChatMsgQueryAndAnswerCountPair() {
        Pair<Integer, Integer> value = getLogic().getChatMsgQueryAndAnswerCountPair().getValue();
        if (value == null) {
            return new Pair<>(0, 0);
        }
        return value;
    }

    private final void initRecycleView() {
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
        if (formatLiveMessageRecyclerView != null) {
            formatLiveMessageRecyclerView.setCanScrollUp(true);
        }
        final FormatLiveMessageRecyclerView formatLiveMessageRecyclerView2 = this.mRecyclerView;
        if (formatLiveMessageRecyclerView2 != null) {
            formatLiveMessageRecyclerView2.setLayoutManager(this.linearLayoutManager);
            formatLiveMessageRecyclerView2.setAdapter(this.messageListAdapter);
            formatLiveMessageRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BQV
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.bottom = (int) UIUtils.dip2Px(formatLiveMessageRecyclerView2.getContext(), 12.0f);
                }
            });
        }
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView3 = this.mRecyclerView;
        if (formatLiveMessageRecyclerView3 != null) {
            formatLiveMessageRecyclerView3.addOnScrollListener(new ASListenerS35S0100000_49(this, 2));
        }
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView4 = this.mRecyclerView;
        if (formatLiveMessageRecyclerView4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(formatLiveMessageRecyclerView4, new AnonymousClass3());
        }
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView5 = this.mRecyclerView;
        if (formatLiveMessageRecyclerView5 != null) {
            formatLiveMessageRecyclerView5.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.1E15
                @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
                public final boolean onFling(int i, int i2) {
                    FormatLiveMessageClipLayout formatLiveMessageClipLayout;
                    FormatLiveMessageClipLayout formatLiveMessageClipLayout2;
                    int iFindLastVisibleItemPosition;
                    if (i2 == 0) {
                        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView6 = this.LIZ.mRecyclerView;
                        if (formatLiveMessageRecyclerView6 != null && formatLiveMessageRecyclerView6.canScrollVertically(1)) {
                            this.LIZ.updateScrollState(FormatLiveMessageUI.ListScrollState.FOCUS);
                            SmoothLinearLayoutManager smoothLinearLayoutManager = this.LIZ.linearLayoutManager;
                            if (smoothLinearLayoutManager != null) {
                                iFindLastVisibleItemPosition = smoothLinearLayoutManager.findLastVisibleItemPosition();
                            } else {
                                iFindLastVisibleItemPosition = 0;
                            }
                            FormatLiveMessageUI formatLiveMessageUI = this.LIZ;
                            int i3 = formatLiveMessageUI.mLastViewedPosition;
                            if (iFindLastVisibleItemPosition > i3) {
                                formatLiveMessageUI.updateNewMessageHint(formatLiveMessageUI.mCurrentHintCount - (iFindLastVisibleItemPosition - i3), "onFling");
                                this.LIZ.mLastViewedPosition = iFindLastVisibleItemPosition;
                            }
                        } else {
                            this.LIZ.updateScrollState(FormatLiveMessageUI.ListScrollState.NORMAL);
                        }
                    }
                    float endY = this.LIZ.getEndY() - this.LIZ.getStartY();
                    C837150Wly c837150Wly = this.LIZ.mExpandHelper;
                    if (c837150Wly != null && (formatLiveMessageClipLayout = c837150Wly.LIZ) != null && formatLiveMessageClipLayout.getVisibility() == 0 && ((formatLiveMessageClipLayout2 = c837150Wly.LIZ) == null || !formatLiveMessageClipLayout2.f)) {
                        if (i2 > 1000) {
                            if (endY > 50.0f && formatLiveMessageClipLayout2.getCurrentState() == PanelState.COLLAPSED) {
                                ALogger.d("FormatLiveMessageUI", "快速下滑，展开");
                                c837150Wly.LIZ(true);
                                return true;
                            }
                        } else if (i2 < -1000 && endY < -50.0f && c837150Wly.LIZ.getCurrentState() == PanelState.EXPANDED) {
                            RecyclerView recyclerView = c837150Wly.LIZIZ;
                            if (recyclerView != null && recyclerView.canScrollVertically(1)) {
                                return false;
                            }
                            ALogger.d("FormatLiveMessageUI", "快速上滑，收起");
                            c837150Wly.LIZ(false);
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20548915Me) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C567050M5s(new ALambdaS933S0100000_49(this, 39)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20548915Me) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C567050M5s(new ALambdaS933S0100000_49(this, 40)));
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public void tryScrollToBottomWhenMessageUpdate() {
        int itemCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryScrollToBottomWhenMessageUpdate canScroll:");
        sb.append(this.mListScrollState);
        sb.append(' ');
        sb.append(this.mIsSmoothScroll);
        ALogger.d("FormatLiveMessageUI", StringBuilderCache.release(sb));
        if (ListScrollState.NORMAL == this.mListScrollState || this.mIsSmoothScroll) {
            this.mIsSmoothScroll = true;
            C1E13 c1e13 = this.messageListAdapter;
            if (c1e13 != null) {
                itemCount = c1e13.getItemCount();
            } else {
                itemCount = 0;
            }
            this.mLastViewedPosition = itemCount - 1;
            FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
            if (formatLiveMessageRecyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(formatLiveMessageRecyclerView, new Runnable() { // from class: X.1E18
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FormatLiveMessageUI formatLiveMessageUI = this.a;
                        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView2 = formatLiveMessageUI.mRecyclerView;
                        if (formatLiveMessageRecyclerView2 != null) {
                            formatLiveMessageRecyclerView2.smoothScrollToPosition(formatLiveMessageUI.mLastViewedPosition);
                        }
                    }
                }, 100L);
            }
        }
    }

    public final void logEnterTipShow() {
        long jLongValue;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        InterfaceC1702306eo<Long> interfaceC1702306eoHl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl13;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtBl12 = formatRoomContext.bl1()) != null) {
            int iIntValue = interfaceC1162204ZtBl12.getValue().intValue();
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 != null && (interfaceC1162204ZtBl13 = formatRoomContext2.bl1()) != null) {
                interfaceC1162204ZtBl13.setValue(Integer.valueOf(iIntValue + 1));
            }
        }
        C2277931DzA formatRoomContext3 = getFormatRoomContext();
        if (formatRoomContext3 != null && (interfaceC1162204ZtZk12 = formatRoomContext3.Zk1()) != null) {
            int iIntValue2 = interfaceC1162204ZtZk12.getValue().intValue();
            C2277931DzA formatRoomContext4 = getFormatRoomContext();
            if (formatRoomContext4 != null && (interfaceC1162204ZtZk13 = formatRoomContext4.Zk1()) != null) {
                interfaceC1162204ZtZk13.setValue(Integer.valueOf(iIntValue2 + 1));
            }
        }
        C2277931DzA formatRoomContext5 = getFormatRoomContext();
        if (formatRoomContext5 != null && (interfaceC1702306eoHl1 = formatRoomContext5.hl1()) != null) {
            jLongValue = interfaceC1702306eoHl1.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2277931DzA formatRoomContext6 = getFormatRoomContext();
            Integer value2 = null;
            if (formatRoomContext6 != null && (interfaceC1162204ZtBl1 = formatRoomContext6.bl1()) != null) {
                value = interfaceC1162204ZtBl1.getValue();
            } else {
                value = null;
            }
            linkedHashMap.put("avatar_message_index", String.valueOf(value));
            linkedHashMap.put("is_welcome", ProfileManager.VERSION);
            if (jLongValue > 0) {
                linkedHashMap.put("response_duration", String.valueOf(System.currentTimeMillis() - jLongValue));
            }
            C2277931DzA formatRoomContext7 = getFormatRoomContext();
            if (formatRoomContext7 != null && (interfaceC1162204ZtZk1 = formatRoomContext7.Zk1()) != null) {
                value2 = interfaceC1162204ZtZk1.getValue();
            }
            linkedHashMap.put("all_avatar_message_index", String.valueOf(value2));
            logServiceLogic.LJIIZILJ("avatar_live_avatar_message", linkedHashMap);
        }
    }

    public final void setEndY(float f) {
        this.endY = f;
    }

    public final void setStartY(float f) {
        this.startY = f;
    }

    /* renamed from: com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI$initRecycleView$3, reason: invalid class name */
    public static final class AnonymousClass3 implements View.OnTouchListener {
        public float a;
        public float b;

        public AnonymousClass3() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View v, MotionEvent event) {
            FormatLiveMessageClipLayout formatLiveMessageClipLayout;
            PanelState currentState;
            int iFindLastVisibleItemPosition;
            int iFindLastVisibleItemPosition2;
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getAction() == 1) {
                this.b = 0.0f;
                FormatLiveMessageUI.this.setEndY(event.getRawY());
                FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = FormatLiveMessageUI.this.mRecyclerView;
                if (formatLiveMessageRecyclerView != null && formatLiveMessageRecyclerView.canScrollVertically(1)) {
                    FormatLiveMessageUI.this.updateScrollState(ListScrollState.FOCUS);
                    SmoothLinearLayoutManager smoothLinearLayoutManager = FormatLiveMessageUI.this.linearLayoutManager;
                    if (smoothLinearLayoutManager != null) {
                        iFindLastVisibleItemPosition2 = smoothLinearLayoutManager.findLastVisibleItemPosition();
                    } else {
                        iFindLastVisibleItemPosition2 = 0;
                    }
                    FormatLiveMessageUI formatLiveMessageUI = FormatLiveMessageUI.this;
                    int i = formatLiveMessageUI.mLastViewedPosition;
                    if (iFindLastVisibleItemPosition2 > i) {
                        formatLiveMessageUI.updateNewMessageHint(formatLiveMessageUI.mCurrentHintCount - (iFindLastVisibleItemPosition2 - i), "onTouch-up");
                        FormatLiveMessageUI.this.mLastViewedPosition = iFindLastVisibleItemPosition2;
                    }
                } else {
                    FormatLiveMessageUI.this.updateScrollState(ListScrollState.NORMAL);
                }
                FormatLiveMessageUI.this.isManualScrollUp = false;
            } else {
                if (event.getAction() == 3) {
                    this.b = 0.0f;
                    FormatLiveMessageUI formatLiveMessageUI2 = FormatLiveMessageUI.this;
                    formatLiveMessageUI2.isManualScrollUp = false;
                    formatLiveMessageUI2.setEndY(event.getRawY());
                    return false;
                }
                if (event.getAction() == 0) {
                    this.a = event.getRawY();
                    this.b = 0.0f;
                    FormatLiveMessageUI.this.setStartY(event.getRawY());
                    return false;
                }
                if (event.getAction() == 2) {
                    float rawY = event.getRawY() - this.a;
                    this.b += rawY;
                    this.a = event.getRawY();
                    if (rawY > 10.0f) {
                        FormatLiveMessageUI formatLiveMessageUI3 = FormatLiveMessageUI.this;
                        if (formatLiveMessageUI3.mEnableFocusWhenMove) {
                            ListScrollState listScrollState = formatLiveMessageUI3.mListScrollState;
                            ListScrollState listScrollState2 = ListScrollState.FOCUS;
                            if (listScrollState != listScrollState2) {
                                formatLiveMessageUI3.updateScrollState(listScrollState2);
                                SmoothLinearLayoutManager smoothLinearLayoutManager2 = FormatLiveMessageUI.this.linearLayoutManager;
                                if (smoothLinearLayoutManager2 != null) {
                                    iFindLastVisibleItemPosition = smoothLinearLayoutManager2.findLastVisibleItemPosition();
                                } else {
                                    iFindLastVisibleItemPosition = 0;
                                }
                                FormatLiveMessageUI formatLiveMessageUI4 = FormatLiveMessageUI.this;
                                int i2 = formatLiveMessageUI4.mLastViewedPosition;
                                if (iFindLastVisibleItemPosition > i2) {
                                    formatLiveMessageUI4.updateNewMessageHint(formatLiveMessageUI4.mCurrentHintCount - (iFindLastVisibleItemPosition - i2), "onTouch-move");
                                    FormatLiveMessageUI.this.mLastViewedPosition = iFindLastVisibleItemPosition;
                                }
                            }
                        }
                    }
                    C837150Wly c837150Wly = FormatLiveMessageUI.this.mExpandHelper;
                    if (c837150Wly != null) {
                        float f = this.b;
                        ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(this, 43);
                        FormatLiveMessageClipLayout formatLiveMessageClipLayout2 = c837150Wly.LIZ;
                        if (formatLiveMessageClipLayout2 == null || formatLiveMessageClipLayout2.getVisibility() != 0 || ((formatLiveMessageClipLayout = c837150Wly.LIZ) != null && formatLiveMessageClipLayout.f)) {
                            return false;
                        }
                        if (rawY > 0.0f && f > 50.0f && formatLiveMessageClipLayout.getCurrentState() == PanelState.COLLAPSED) {
                            ALogger.d("FormatLiveMessageUI", "向下滑，展开");
                            c837150Wly.LIZ(true);
                            aLambdaS880S0100000_49.invoke();
                            return true;
                        }
                        if (rawY < 0.0f && f < -50.0f) {
                            FormatLiveMessageClipLayout formatLiveMessageClipLayout3 = c837150Wly.LIZ;
                            if (formatLiveMessageClipLayout3 != null) {
                                currentState = formatLiveMessageClipLayout3.getCurrentState();
                            } else {
                                currentState = null;
                            }
                            if (currentState == PanelState.EXPANDED) {
                                RecyclerView recyclerView = c837150Wly.LIZIZ;
                                if (recyclerView != null && recyclerView.canScrollVertically(1)) {
                                    return false;
                                }
                                ALogger.d("FormatLiveMessageUI", "向上滑，收起");
                                c837150Wly.LIZ(false);
                                aLambdaS880S0100000_49.invoke();
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
    }

    private final void tryAddUnreadCount(int i) {
        updateNewMessageHint(this.mCurrentHintCount + i, "addMessage");
        tryScrollToBottomWhenHintMax();
    }

    private final C1E12 getLoadingHelper(C1E13 c1e13) {
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && C2277361DyF.LIZJ(formatRoomContext)) {
            return null;
        }
        return new C1E12(c1e13, this);
    }

    private final boolean showMessageFilter(C1E1A c1e1a) {
        if (cacheMessageFilter(c1e1a) || checkFilterByTyper(c1e1a)) {
            return true;
        }
        CharSequence charSequence = c1e1a.LIZ;
        if (charSequence == null) {
            charSequence = "";
        }
        if (charSequence.length() == 0) {
            return true;
        }
        return false;
    }

    private final void tryStartTyper(C1E1A c1e1a) {
        if (c1e1a.LJIILIIL && c1e1a.LJIIZILJ == 0) {
            c1e1a.LIZJ();
            this.currentTyper = c1e1a.LJIJ;
            this.typerMesageData.put(c1e1a.LJIIL, c1e1a);
        }
    }

    public final void onChange(FormatLiveBaseMessage formatLiveBaseMessage) {
        tryAddUnreadCount(1);
        tryScrollToBottomWhenMessageUpdate();
        if ((formatLiveBaseMessage instanceof C1E1A) && ((C1E1A) formatLiveBaseMessage).LJ) {
            forceScrollToBottom();
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public void updateChatMsgQueryAndAnswerCountPair(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        getLogic().getChatMsgQueryAndAnswerCountPair().setValue(pair);
    }

    private final boolean cacheMessageFilter(C1E1A c1e1a) {
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || !C2277361DyF.LIZLLL(formatRoomContext)) {
            return false;
        }
        String str = this.cacheMsgId;
        if (str == null) {
            return true;
        }
        if (str.length() > 0 && Intrinsics.areEqual(this.cacheMsgId, c1e1a.LIZIZ)) {
            return true;
        }
        return false;
    }

    private final boolean checkFilterByTyper(C1E1A c1e1a) {
        C1E1A c1e1aFindMessageByTyperMsgId;
        if (c1e1a.LJIIL.length() == 0 || (c1e1aFindMessageByTyperMsgId = findMessageByTyperMsgId(c1e1a.LJIIL)) == null) {
            return false;
        }
        c1e1aFindMessageByTyperMsgId.LIZIZ(new C1CYY(c1e1a.LJIIL, String.valueOf(c1e1a.LIZ), c1e1a.LJIILJJIL, c1e1a.LJIJI));
        return true;
    }

    private final void initRecycleViewStyle(Context context) {
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        Observable<AbstractC1443570nYm<FormatLiveRoom>> observableOnValueChanged;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162704ZyPl12 = formatRoomContext.pl1()) != null && (value = interfaceC1162704ZyPl12.getValue()) != null) {
            initCustomConfig(context, value.getCustomConfig());
        }
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162704ZyPl1 = formatRoomContext2.pl1()) != null && (observableOnValueChanged = interfaceC1162704ZyPl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, context, 5), 17));
        }
    }

    private final void switchParamsToExpand(Context context) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.messageContainer;
        ConstraintLayout.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
            if (layoutParams2 != null) {
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                layoutParams2.setMargins((int) FormatUtil.LIZIZ(12, context), (int) FormatUtil.LIZIZ(100, context), 0, (int) FormatUtil.LIZIZ(89, context));
            }
        }
        ViewGroup viewGroup2 = this.messageContainer;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.mExpandContainer = (FormatLiveMessageClipLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.o8v);
        this.mCollapseContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.o8t);
        this.mNewMessageHintView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.qtd);
        this.mNewMessageCountView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.qte);
        this.messageContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.qs1);
        return viewOnCreateView;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public void showMessage(C1E1A c1e1a) {
        if (c1e1a != null) {
            if (c1e1a.LJIIJJI) {
                if (this.messageListAdapter != null) {
                    getLogic().showMessage(c1e1a);
                    return;
                } else {
                    this.data.add(c1e1a);
                    return;
                }
            }
            if (!c1e1a.LJ && showMessageFilter(c1e1a)) {
                return;
            }
            if (this.messageListAdapter != null) {
                getLogic().showMessage(c1e1a);
            } else {
                this.data.add(c1e1a);
            }
            tryStartTyper(c1e1a);
        }
    }

    public final void updateScrollState(ListScrollState listScrollState) {
        int itemCount;
        if (this.mListScrollState == listScrollState) {
            return;
        }
        this.mListScrollState = listScrollState;
        if (ListScrollState.NORMAL == listScrollState) {
            int itemCount2 = 0;
            updateNewMessageHint(0, LiveAudienceAvatarConfig.DEFAULT);
            SmoothLinearLayoutManager smoothLinearLayoutManager = this.linearLayoutManager;
            if (smoothLinearLayoutManager != null) {
                smoothLinearLayoutManager.LJIILLIIL(1.0f);
            }
            FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
            if (formatLiveMessageRecyclerView != null) {
                C1E13 c1e13 = this.messageListAdapter;
                if (c1e13 != null) {
                    itemCount = c1e13.getItemCount();
                } else {
                    itemCount = 0;
                }
                formatLiveMessageRecyclerView.smoothScrollToPosition(itemCount - 1);
            }
            C1E13 c1e132 = this.messageListAdapter;
            if (c1e132 != null) {
                itemCount2 = c1e132.getItemCount();
            }
            this.mLastViewedPosition = itemCount2 - 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMessageUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.formatLiveComponentContentPlayerApi$delegate = getInjectionAware().LJI(this, IFormatLiveComponentContentPlayerApi.class, null);
        this.data = new ArrayList<>();
        this.typerMesageData = new LinkedHashMap();
        this.mListScrollState = ListScrollState.NORMAL;
    }

    private final C1E1A findMessageByTyperMsgId(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1E1A value = null;
        if (z) {
            return null;
        }
        try {
            for (Map.Entry<String, C1E1A> entry : this.typerMesageData.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), str)) {
                    value = entry.getValue();
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.int1.cleanscreen.mes.FormatLiveMessageUI", "findMessageByTyperMsgId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return value;
    }

    private final void updateMessageHintLayout(boolean z) {
        ConstraintSet constraintSet = new ConstraintSet();
        ViewGroup viewGroup = this.messageContainer;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        constraintSet.clone((ConstraintLayout) viewGroup);
        if (z) {
            constraintSet.clear(R.id.qtd, 7);
            constraintSet.clear(R.id.qtd, 2);
            constraintSet.connect(R.id.qtd, 6, 0, 6);
        } else {
            constraintSet.clear(R.id.qtd, 6);
            constraintSet.clear(R.id.qtd, 7);
            constraintSet.clear(R.id.qtd, 1);
            constraintSet.clear(R.id.qtd, 2);
            constraintSet.connect(R.id.qtd, 6, 0, 6);
            constraintSet.connect(R.id.qtd, 7, 0, 7);
        }
        ViewGroup viewGroup2 = this.messageContainer;
        Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        constraintSet.applyTo((ConstraintLayout) viewGroup2);
    }

    public final void adjustLayoutRightMargin(C19900912my c19900912my) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.o8u);
        if (c19900912my != null) {
            ViewGroup.LayoutParams layoutParams = null;
            if (c19900912my.LIZ) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.rightMargin = c19900912my.LIZIZ + ((int) UtilityKotlinExtentionsKt.LJIIIZ(24.0f));
                }
                updateMessageHintLayout(true);
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.rightMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(30.0f);
                }
                updateMessageHintLayout(false);
            }
            getMyView().requestLayout();
            forceScrollToBottom();
        }
    }

    @Subscribe
    public final void onFormatInputHeightChangeEvent(C2277311DyA event) {
        int iLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        final int iLIZIZ = event.LIZ;
        View myView = getMyView();
        if (myView != null) {
            iLJ = LayoutParamExtensionsKt.LJ(myView);
        } else {
            iLJ = 0;
        }
        if (iLIZIZ <= C1621630sBy.LIZIZ(89.0f)) {
            iLIZIZ = (int) C1621630sBy.LIZIZ(89.0f);
        }
        if (iLJ == iLIZIZ) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iLJ, iLIZIZ);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(this, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0Wlx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                FormatLiveMessageClipLayout formatLiveMessageClipLayout;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(animation, "animation");
                FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.a.mRecyclerView;
                if (formatLiveMessageRecyclerView != null) {
                    formatLiveMessageRecyclerView.scrollBy(0, formatLiveMessageRecyclerView.computeVerticalScrollRange());
                }
                FormatLiveMessageClipLayout formatLiveMessageClipLayout2 = this.a.mExpandContainer;
                if (formatLiveMessageClipLayout2 != null && formatLiveMessageClipLayout2.getVisibility() == 0 && (formatLiveMessageClipLayout = this.a.mExpandContainer) != null) {
                    int i = iLIZIZ;
                    String str = formatLiveMessageClipLayout.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateFullHeight: fullHeight=");
                    sb.append(formatLiveMessageClipLayout.c);
                    sb.append(", clipHeight=");
                    sb.append(formatLiveMessageClipLayout.b);
                    sb.append(", scrollOffset=");
                    RecyclerView recyclerView = formatLiveMessageClipLayout.e;
                    if (recyclerView != null) {
                        numValueOf = Integer.valueOf(recyclerView.computeVerticalScrollOffset());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.d(str, StringBuilderCache.release(sb));
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(formatLiveMessageClipLayout.getMeasuredHeight() - i, 0);
                    formatLiveMessageClipLayout.c = iCoerceAtLeast;
                    formatLiveMessageClipLayout.b = RangesKt___RangesKt.coerceAtMost(formatLiveMessageClipLayout.b, iCoerceAtLeast);
                    formatLiveMessageClipLayout.invalidate();
                }
            }
        });
        valueAnimatorOfInt.start();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        TextView textView = this.mNewMessageCountView;
        if (textView != null) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            textView.getPaint().setTextSize(textView.getTextSize());
            textView.setWidth(((int) textView.getPaint().measureText("99+条新消息")) + ((int) UtilityKotlinExtentionsKt.LJIIIZ(6.0f)));
        }
        Context context = myView.getContext();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = new CompositeDisposable();
        this.linearLayoutManager = new SmoothLinearLayoutManager(context, 1);
        Intrinsics.checkNotNull(context);
        C1E13 c1e13 = new C1E13(context, getLifecycleOwner(), this.data);
        this.mLoadingHelper = getLoadingHelper(c1e13);
        this.messageListAdapter = c1e13;
        initRecycleViewStyle(context);
        View view = this.mNewMessageHintView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 17));
        }
        observeUIState();
        EventBusWrapper.register(this);
        openningShowAsMessage();
        getCacheMsgId();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi
    public void showHistoryMessageList(List<? extends C1E1A> list) {
        int itemCount;
        Unit unit;
        if (list != null) {
            if (this.messageListAdapter != null) {
                for (FormatLiveBaseMessage formatLiveBaseMessage : list) {
                    C1E13 c1e13 = this.messageListAdapter;
                    if (c1e13 != null) {
                        c1e13.LLLLIL(this.data.size(), formatLiveBaseMessage);
                    }
                    onChange(formatLiveBaseMessage);
                    try {
                        C1E13 c1e132 = this.messageListAdapter;
                        if (c1e132 != null) {
                            itemCount = c1e132.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        int i = itemCount - 1;
                        this.mLastViewedPosition = i;
                        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
                        if (formatLiveMessageRecyclerView != null) {
                            formatLiveMessageRecyclerView.scrollToPosition(i);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.int1.cleanscreen.mes.FormatLiveMessageUI", "showHistoryMessageList", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            } else {
                this.data.addAll(list);
            }
        }
        showOuterWelcomeInner();
    }

    public final void initCustomConfig(Context context, FormatLiveRoom.CustomConfig customConfig) {
        if (customConfig != null && customConfig.getEnableMessageExpand()) {
            this.mRecyclerView = (FormatLiveMessageRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.qtc);
            switchParamsToExpand(context);
            FormatLiveMessageClipLayout formatLiveMessageClipLayout = this.mExpandContainer;
            if (formatLiveMessageClipLayout != null) {
                formatLiveMessageClipLayout.setVisibility(0);
            }
            this.canExpand = true;
        } else {
            ViewGroup viewGroup = this.mCollapseContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            this.mRecyclerView = (FormatLiveMessageRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.qtb);
        }
        FormatLiveMessageRecyclerView formatLiveMessageRecyclerView = this.mRecyclerView;
        if (formatLiveMessageRecyclerView != null) {
            formatLiveMessageRecyclerView.setItemAnimator(null);
        }
        this.mExpandHelper = new C837150Wly(this.mExpandContainer, this.mRecyclerView, getFormatRoomContext());
        initRecycleView();
    }

    public final void updateNewMessageHint(int i, String str) {
        String strValueOf;
        if (ListScrollState.NORMAL != this.mListScrollState && i > 0) {
            this.mCurrentHintCount = i;
            TextView textView = this.mNewMessageCountView;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (i < 100) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "99+";
            }
            TextView textView2 = this.mNewMessageCountView;
            if (textView2 != null) {
                textView2.setText(getMyView().getContext().getResources().getString(R.string.__res_0x7f11935d, strValueOf));
            }
            View view = this.mNewMessageHintView;
            if (view == null || view.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
                translateAnimation.setDuration(100L);
                View view2 = this.mNewMessageHintView;
                if (view2 != null) {
                    view2.startAnimation(translateAnimation);
                }
            }
            View view3 = this.mNewMessageHintView;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.mNewMessageHintView;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        this.mCurrentHintCount = 0;
    }
}
