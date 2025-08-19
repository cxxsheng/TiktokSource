package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C0XF0;
import X.C269880Ab9;
import X.C270860Acj;
import X.C655670Pgw;
import X.C668970Q5s;
import X.C849740XEz;
import X.InterfaceC271390Ada;
import X.InterfaceC655140Pg5;
import X.InterfaceC655790Ph8;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListItemViewHolder;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public abstract class BaseSecondLevelTabFragment extends BaseTabFragment implements InterfaceC655140Pg5 {
    public InterfaceC271390Ada commonOrderSongViewModel;
    public final long delayTime;
    public KtvCommonEmptyView emptyView;
    public Function0<Unit> fragmentReadyAction;
    public boolean fragmentReadyState;
    public final boolean ktvOrderSongDialogLoadOpt;
    public CommonSongListView musicListRecyclerView;
    public C270860Acj secondLevelTabData;

    public Function1<C849740XEz, Unit> getCustomItemViewBinderAction() {
        return null;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/secondleveltab/BaseSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSecondLevelTabFragment";
    }

    public void recordInitialLoadTime() {
    }

    @Override // X.InterfaceC655140Pg5
    public void resetData() {
    }

    public final InterfaceC271390Ada getCommonOrderSongViewModel() {
        return this.commonOrderSongViewModel;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final KtvCommonEmptyView getEmptyView() {
        return this.emptyView;
    }

    public final CommonSongListView getMusicListRecyclerView() {
        return this.musicListRecyclerView;
    }

    public final C270860Acj getSecondLevelTabData() {
        return this.secondLevelTabData;
    }

    public final C270860Acj getSecondTabData() {
        return this.secondLevelTabData;
    }

    @Override // X.InterfaceC655140Pg5
    public boolean isFragmentReady() {
        return this.fragmentReadyState;
    }

    @Override // X.InterfaceC655140Pg5
    public String getSecondLevelTabName() {
        return this.secondLevelTabData.LIZ;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.fragmentReadyState = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0PgS] */
    public C0XF0<MusicPanel, RecyclerView.ViewHolder> createCommonSongListItemViewBinder() {
        final ?? r0 = new InterfaceC655790Ph8() { // from class: X.0PgS
            @Override // X.InterfaceC655790Ph8
            public final void LIZ() {
            }

            @Override // X.InterfaceC655790Ph8
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC655790Ph8
            public final void LIZJ() {
            }

            @Override // X.InterfaceC655790Ph8
            public final void LIZLLL(MusicPanel musicPanel, C655810PhA favoriteCallback) {
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
            }

            @Override // X.InterfaceC655790Ph8
            public final void LJ() {
            }

            @Override // X.InterfaceC655790Ph8
            public final void LJFF() {
            }

            @Override // X.InterfaceC655790Ph8
            public final void LJI(MusicPanel musicPanel, C655810PhA favoriteCallback) {
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
            }
        };
        return new C0XF0<MusicPanel, CommonSongListItemViewHolder>(r0) { // from class: X.0Ph9
            public final InterfaceC655790Ph8 b;

            {
                this.b = r0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d6a, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new CommonSongListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, MusicPanel musicPanel) {
                KtvMusic music;
                String strLJIIJ;
                String string;
                String string2;
                String str;
                String strLJIJJ;
                CommonSongListItemViewHolder viewHolder2 = (CommonSongListItemViewHolder) viewHolder;
                MusicPanel data = musicPanel;
                Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                viewHolder2.getClass();
                MusicPanel musicPanel2 = viewHolder2.j;
                String coverUrl = null;
                if (musicPanel2 != null) {
                    music = musicPanel2.getMusic();
                } else {
                    music = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(music, data.getMusic());
                viewHolder2.j = data;
                if (!zAreEqual) {
                    if (data.getDummyFooter()) {
                        InterfaceC655790Ph8 interfaceC655790Ph8 = viewHolder2.a;
                        if (interfaceC655790Ph8 != null) {
                            interfaceC655790Ph8.LJ();
                        }
                        View view = (View) viewHolder2.i.getValue();
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        View view2 = (View) viewHolder2.b.getValue();
                        if (view2 != null) {
                            view2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    View view3 = (View) viewHolder2.i.getValue();
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    View view4 = (View) viewHolder2.b.getValue();
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    TextView textView = (TextView) viewHolder2.e.getValue();
                    String str2 = "";
                    if (textView != null) {
                        KtvMusic music2 = data.getMusic();
                        if (music2 == null || (strLJIJJ = music2.LJIJJ()) == null || (string2 = StringsKt__StringsKt.trimStart((CharSequence) strLJIJJ).toString()) == null) {
                            string2 = "";
                        }
                        InterfaceC655790Ph8 interfaceC655790Ph82 = viewHolder2.a;
                        if (interfaceC655790Ph82 != null) {
                            interfaceC655790Ph82.LIZIZ();
                            str = "";
                        } else {
                            str = null;
                        }
                        InterfaceC655790Ph8 interfaceC655790Ph83 = viewHolder2.a;
                        if (interfaceC655790Ph83 != null) {
                            interfaceC655790Ph83.LIZ();
                        }
                        C309490Bxw.LJFF(0, textView, string2, str);
                    }
                    TextView textView2 = (TextView) viewHolder2.f.getValue();
                    if (textView2 != null) {
                        KtvMusic music3 = data.getMusic();
                        if (music3 != null && (strLJIIJ = music3.LJIIJ()) != null && (string = StringsKt__StringsKt.trimStart((CharSequence) strLJIIJ).toString()) != null) {
                            str2 = string;
                        }
                        textView2.setText(str2);
                    }
                    View view5 = (View) viewHolder2.f.getValue();
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    HSImageView hSImageView = (HSImageView) viewHolder2.c.getValue();
                    KtvMusic music4 = data.getMusic();
                    if (music4 != null) {
                        coverUrl = music4.getCoverUrl();
                    }
                    ImageLoader.LJ(C1621630sBy.LIZJ(28.0f), C1621630sBy.LIZJ(28.0f), hSImageView, coverUrl);
                    KtvMusic music5 = data.getMusic();
                    if (music5 != null && music5.LJIIJJI() > 0) {
                        View view6 = (View) viewHolder2.d.getValue();
                        if (view6 != null) {
                            view6.setVisibility(0);
                        }
                        long currentMusicDuration = KtvMusic.I.getCurrentMusicDuration(data.getMusic());
                        TextView textView3 = (TextView) viewHolder2.d.getValue();
                        if (textView3 != null) {
                            long j = 60;
                            String str3 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(currentMusicDuration / j), Long.valueOf(currentMusicDuration % j)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            textView3.setText(str3);
                        }
                        KtvUtilsKt.LJJIZ(currentMusicDuration, (View) viewHolder2.d.getValue());
                    } else {
                        View view7 = (View) viewHolder2.d.getValue();
                        if (view7 != null) {
                            view7.setVisibility(8);
                        }
                    }
                }
                View view8 = (View) viewHolder2.g.getValue();
                if (view8 != null) {
                    view8.setVisibility(0);
                }
                viewHolder2.i2(data.getMusic().LJJIIZI());
                int state = data.getState();
                int progress = data.getProgress();
                if (state != 1) {
                    if (state != 2) {
                        if (state != 4 && state != 5) {
                            return;
                        }
                        viewHolder2.j2(true);
                        return;
                    }
                    TextView textViewH2 = viewHolder2.h2();
                    if (textViewH2 != null) {
                        KtvOrderSongThemeManager.LIZJ(102, textViewH2);
                    }
                    TextView textViewH22 = viewHolder2.h2();
                    if (textViewH22 != null) {
                        textViewH22.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
                    }
                    TextView textViewH23 = viewHolder2.h2();
                    if (textViewH23 == null) {
                        return;
                    }
                    textViewH23.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e28, Integer.valueOf(progress)));
                    return;
                }
                viewHolder2.j2(false);
            }
        };
    }

    public Function1<C655670Pgw, Unit> getHandleLoadMoreAction() {
        return AFLambdaS369S0000000_15.get$arr$(38);
    }

    public boolean isBusinessDataEmpty() {
        return this.secondLevelTabData.LJI.isEmpty();
    }

    public final boolean isDataPrepare() {
        if (this.commonOrderSongViewModel != null && TextUtils.isEmpty(this.secondLevelTabData.LIZ)) {
            return true;
        }
        return false;
    }

    public final void notifyDataIfNeed() {
        Function0<Unit> function0 = this.fragmentReadyAction;
        if (function0 == null) {
            setDataAndNotify(this.secondLevelTabData, getFillAdapterDataAction(null));
        } else {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() {
        CommonSongListView commonSongListView = this.musicListRecyclerView;
        if (commonSongListView != null) {
            commonSongListView.setHandleLoadMoreAction(getHandleLoadMoreAction());
        }
        CommonSongListView commonSongListView2 = this.musicListRecyclerView;
        if (commonSongListView2 != null) {
            commonSongListView2.setCommonSongListItemViewBinder(createCommonSongListItemViewBinder());
        }
        CommonSongListView commonSongListView3 = this.musicListRecyclerView;
        if (commonSongListView3 != null) {
            commonSongListView3.setCustomItemViewBinderAction(getCustomItemViewBinderAction());
        }
        CommonSongListView commonSongListView4 = this.musicListRecyclerView;
        if (commonSongListView4 != null) {
            commonSongListView4.LJIJJLI();
        }
        this.fragmentReadyState = true;
        if (this.ktvOrderSongDialogLoadOpt) {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0PgR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.notifyDataIfNeed();
                }
            }, this.delayTime);
        } else {
            notifyDataIfNeed();
        }
    }

    public final void setCommonOrderSongViewModel(InterfaceC271390Ada interfaceC271390Ada) {
        this.commonOrderSongViewModel = interfaceC271390Ada;
    }

    public final void setEmptyView(KtvCommonEmptyView ktvCommonEmptyView) {
        this.emptyView = ktvCommonEmptyView;
    }

    @Override // X.InterfaceC655140Pg5
    public void setFragmentReadyAction(Function0<Unit> function0) {
        this.fragmentReadyAction = function0;
    }

    public final void setMusicListRecyclerView(CommonSongListView commonSongListView) {
        this.musicListRecyclerView = commonSongListView;
    }

    @Override // X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list) {
        return AFLambdaS477S0000000_15.get$arr$(3);
    }

    public final void setSecondLevelTabData(C270860Acj c270860Acj) {
        Intrinsics.checkNotNullParameter(c270860Acj, "<set-?>");
        this.secondLevelTabData = c270860Acj;
    }

    public final void prepareData(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.secondLevelTabData = secondLevelTabData;
        this.commonOrderSongViewModel = interfaceC271390Ada;
    }

    public BaseSecondLevelTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        boolean z;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.secondLevelTabData = secondLevelTabData;
        this.commonOrderSongViewModel = interfaceC271390Ada;
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            z = true;
        } else {
            z = false;
        }
        this.ktvOrderSongDialogLoadOpt = !z;
        this.delayTime = ((Number) C668970Q5s.LLILZ.getValue(null, C668970Q5s.LIZ[126])).longValue();
    }

    @Override // X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj secondLevelTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        int value;
        String str;
        boolean z;
        C270860Acj c270860AcjTj;
        Pair<Integer, UpdateTabType> pairGX;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
        if (this.musicListRecyclerView == null) {
            return;
        }
        if (secondLevelTabData.LJFF.isEmpty() && isBusinessDataEmpty()) {
            KtvCommonEmptyView ktvCommonEmptyView = this.emptyView;
            if (ktvCommonEmptyView != null) {
                UtilityKotlinExtentionsKt.LJIL(ktvCommonEmptyView);
            }
            CommonSongListView commonSongListView = this.musicListRecyclerView;
            if (commonSongListView != null) {
                UtilityKotlinExtentionsKt.LJIJI(commonSongListView);
                return;
            }
            return;
        }
        InterfaceC271390Ada interfaceC271390Ada = this.commonOrderSongViewModel;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null) {
            value = pairGX.getFirst().intValue();
        } else {
            value = FirstLevelTab.Unknown.getValue();
        }
        InterfaceC271390Ada interfaceC271390Ada2 = this.commonOrderSongViewModel;
        if (interfaceC271390Ada2 == null || (c270860AcjTj = interfaceC271390Ada2.Tj(value)) == null || (str = c270860AcjTj.LIZ) == null) {
            str = "";
        }
        if (value != secondLevelTabData.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !Intrinsics.areEqual(str, secondLevelTabData.LIZ);
        if (this.ktvOrderSongDialogLoadOpt && (z || z2)) {
            return;
        }
        if ((!secondLevelTabData.LJFF.isEmpty()) || !isBusinessDataEmpty()) {
            KtvCommonEmptyView ktvCommonEmptyView2 = this.emptyView;
            if (ktvCommonEmptyView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(ktvCommonEmptyView2);
            }
            CommonSongListView commonSongListView2 = this.musicListRecyclerView;
            if (commonSongListView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(commonSongListView2);
            }
            CommonSongListView commonSongListView3 = this.musicListRecyclerView;
            if (commonSongListView3 != null) {
                commonSongListView3.LJJI(secondLevelTabData, fillAdapterDataAction);
            }
            recordInitialLoadTime();
        }
    }

    @Override // X.InterfaceC655140Pg5
    public void onSecondLevelTabSelectStateChange(boolean z, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType, C270860Acj c270860Acj) {
        Intrinsics.checkNotNullParameter(secondLevelTabViewSelectedType, "secondLevelTabViewSelectedType");
    }
}
