package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs;

import X.AbstractC651110PZa;
import X.C0BSD;
import X.C0C62;
import X.C0PV9;
import X.C0PVZ;
import X.C0PZX;
import X.C0PZY;
import X.C0PZZ;
import X.C269190Aa2;
import X.C269950AbG;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C650040PUx;
import X.C651130PZc;
import X.C651180PZh;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC649360PSh;
import X.InterfaceC649980PUr;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvPreviewSongsWidget extends LiveWidget implements InterfaceC649980PUr {
    public final KtvPreviewSongsViewModel a;
    public final KtvContext b;
    public final boolean c;
    public final boolean d;
    public final CompositeDisposable e;
    public RecyclerView f;
    public C0PZX g;
    public final int h;
    public List<MusicPanel> i;
    public boolean j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3daf;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        this.a.e = false;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
        this.a.e = true;
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        this.a.sU0();
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
        this.a.O10();
        this.b.h.LIZJ(this);
        this.e.clear();
        C0PZX c0pzx = this.g;
        if (c0pzx != null) {
            c0pzx.d.cancel();
        }
    }

    public final void Ig() {
        C0PVZ curState;
        this.a.s = true;
        int iLJ = C269950AbG.LJ(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvPreviewSongsWidget: KtvRoomEnterGetOrderSongSuccess, selectedCount=");
        sb.append(iLJ);
        sb.append(", curState=");
        InterfaceC649360PSh value = this.b.ol1().getValue();
        if (value != null) {
            curState = value.getCurState();
        } else {
            curState = null;
        }
        sb.append(curState);
        ALogger.w("KtvPreviewSongsWidget", StringBuilderCache.release(sb));
        C0PV9 c0pv9 = C0PV9.LIZ;
        KtvContext ktvContext = this.b;
        c0pv9.getClass();
        if (C0PV9.LJIIIZ(ktvContext) && KtvPreviewSongsViewModel.cl1(this.a)) {
            this.a.fl1("getOrderSongList", true);
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(this.a);
        }
        C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
        if (c650040PUxLIZ2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ2.e.LIZ(c650040PUxLIZ2, C650040PUx.p[3])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new KtvPreviewSongsWidget$onBizEnterRoom$1(this), 270))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
        if (c650040PUxLIZ3 != null) {
            if (((Boolean) ((InterfaceC1162304Zu) c650040PUxLIZ3.n.LIZ(c650040PUxLIZ3, C650040PUx.p[12])).getValue()).booleanValue()) {
                Ig();
            }
            RxUtilKt.LIZIZ(c650040PUxLIZ3.il1(new AConsumerS102S0100000_15(this, 269)), this.e);
        }
        this.a.Oe0();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.b.h.LIZ(this);
        this.contentView.setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ukz);
        this.f = recyclerView;
        if (recyclerView != null) {
            final Context context = this.context;
            recyclerView.setLayoutManager(new SSLinearLayoutManager(context) { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget$initViews$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    KtvPreviewSongsWidget ktvPreviewSongsWidget = this.a;
                    if (!ktvPreviewSongsWidget.j) {
                        ktvPreviewSongsWidget.j = true;
                    }
                }
            });
        }
        this.contentView.setBackground(null);
        C0PZX c0pzx = new C0PZX(this.d, this.c);
        this.g = c0pzx;
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c0pzx);
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS846S0100000_15(this, 469));
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel = this.a;
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) ktvPreviewSongsViewModel.p.LIZ(ktvPreviewSongsViewModel, KtvPreviewSongsViewModel.v[0])).onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new KtvPreviewSongsWidget$initData$1(this), 270));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        Disposable disposableSubscribe2 = this.a.bl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new KtvPreviewSongsWidget$initData$2(this), 270));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.e);
        }
        if (this.a.al1().getValue().booleanValue() || !this.a.dl1()) {
            this.contentView.setVisibility(8);
        }
        this.a.onInit();
    }

    public final void onRefreshEvent(AbstractC651110PZa abstractC651110PZa) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C0PZY c0pzy;
        String strLJFF;
        String strLIZ;
        String str;
        Boolean boolValueOf;
        String strLJIJJLI;
        boolean z;
        InterfaceC312270C5u value;
        IRoom value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshEvent: ");
        sb.append(abstractC651110PZa);
        ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb));
        if (this.a.al1().getValue().booleanValue()) {
            return;
        }
        if (abstractC651110PZa instanceof C0PZZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new round isContentViewNeedShown:isContentViewNeedShown, list size:");
            C0PZZ c0pzz = (C0PZZ) abstractC651110PZa;
            sb2.append(c0pzz.LIZ.size());
            ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb2));
            List<MusicPanel> list = c0pzz.LIZ;
            this.i = list;
            C0PZX c0pzx = this.g;
            if (c0pzx != null) {
                c0pzx.LLLLIL(CollectionsKt___CollectionsKt.take(list, this.h));
            }
            List<MusicPanel> list2 = c0pzz.LIZ;
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null) {
                InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJIIJ.getRoom();
                if (room == null || (value2 = room.getValue()) == null) {
                    strLJFF = "";
                } else {
                    strLJFF = C270760AcZ.LJFF(value2);
                }
                String strLIZ2 = C270760AcZ.LIZ(null);
                String strLJII = C270760AcZ.LJII(interfaceC1591810rPsLJIIJ);
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                Intrinsics.checkNotNullParameter(c0c62LJFF, "<this>");
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJFF.LJJ();
                char c = 1;
                if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZ(value)) {
                    strLIZ = "ktv";
                } else {
                    strLIZ = C270760AcZ.LIZ(null);
                }
                for (MusicPanel musicPanel : list2) {
                    KtvLoggerHelper ktvLoggerHelper = KtvLoggerHelper.LIZ;
                    String fromRequestType = musicPanel.getFromRequestType();
                    long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                    String strLJIJJ = musicPanel.getMusic().LJIJJ();
                    if (strLJIJJ == null) {
                        strLJIJJ = "";
                    }
                    long jLJIILIIL2 = musicPanel.getMusic().LJIILIIL();
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("song_type", C309490Bxw.LIZIZ(musicPanel.getMusic()));
                    pairArr[c] = TuplesKt.to("artist_id", musicPanel.getArtistIdsString());
                    String strLJIIJ = musicPanel.getMusic().LJIIJ();
                    if (strLJIIJ == null) {
                        strLJIIJ = "";
                    }
                    pairArr[2] = TuplesKt.to("artist_name", strLJIIJ);
                    List<String> tags = musicPanel.getMusic().getTags();
                    if (tags != null && tags.contains("原唱") == c) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[3] = TuplesKt.to("is_original_flag", str);
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    KtvMusic music = musicPanel.getMusic();
                    if (music != null && (strLJIJJLI = music.LJIJJLI()) != null) {
                        if (strLJIJJLI.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        boolValueOf = null;
                    }
                    String strLJIIJ2 = musicPanel.getMusic().LJIIJ();
                    if (strLJIIJ2 == null) {
                        strLJIIJ2 = "";
                    }
                    ktvLoggerHelper.LJJLIIIIJ(musicPanel, strLJFF, strLIZ2, fromRequestType, jLJIILIIL, strLIZ, strLJII, strLJIJJ, jLJIILIIL2, mapHashMapOf, null, null, null, null, boolValueOf, strLJIIJ2);
                    c = 1;
                }
                return;
            }
            return;
        }
        if (abstractC651110PZa instanceof C651180PZh) {
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C0PZY) && (c0pzy = (C0PZY) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractC651110PZa.getClass();
                c0pzy.i2(false);
                return;
            }
            return;
        }
        if (abstractC651110PZa instanceof C651130PZc) {
            if (!this.a.bl1().getValue().booleanValue()) {
                return;
            }
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(667L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(217L);
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0PZb
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a.a.fl1("UnloadWidgetAfterAnimation", false);
                }
            });
            this.contentView.startAnimation(animationSet);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public KtvPreviewSongsWidget(KtvPreviewSongsViewModel viewModel, KtvContext ktvContext, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.a = viewModel;
        this.b = ktvContext;
        this.c = z;
        this.d = z2;
        this.e = new CompositeDisposable();
        this.h = viewModel.c;
    }
}
