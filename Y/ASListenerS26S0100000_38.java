package Y;

import X.AbstractC19259810Gj;
import X.C0BRV;
import X.C10CQ;
import X.C10DW;
import X.C10HT;
import X.C10IR;
import X.C10PQ;
import X.C1220130hkO;
import X.C1758230vkI;
import X.C19259410Gf;
import X.C19328110cm;
import X.InterfaceC19416410r1;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationSearchState;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationSearchState;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.game.section.MiniGameNormalSection;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryServiceManagePage;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.ui.CardEntryEditActivity;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class ASListenerS26S0100000_38 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 7:
            case 11:
            case 12:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 2:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 13:
            case 15:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$6(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS26S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C19259410Gf) aSListenerS26S0100000_38.l0).e = i;
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((AbstractC19259810Gj) aSListenerS26S0100000_38.l0).e = i;
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$10(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((CardEntryEditActivity) aSListenerS26S0100000_38.l0).Z3();
    }

    public static final void onScrollStateChanged$11(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1 && (function0 = ((C10DW) aSListenerS26S0100000_38.l0).e) != null) {
            function0.invoke();
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C19328110cm c19328110cm = ((RecommendUserDialogFragment) aSListenerS26S0100000_38.l0).mActionManager;
        if (!c19328110cm.LIZIZ && i == 1) {
            c19328110cm.LIZIZ = true;
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((C10CQ) aSListenerS26S0100000_38.l0).LIZ();
    }

    public static final void onScrollStateChanged$3(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((C10PQ) aSListenerS26S0100000_38.l0).ZV();
    }

    public static final void onScrollStateChanged$7(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        AppCompatEditText appCompatEditText = ((RawFamiliarFriendsFragment) aSListenerS26S0100000_38.l0).H;
        if (appCompatEditText != null && appCompatEditText.isFocused()) {
            RawFamiliarFriendsFragment rawFamiliarFriendsFragment = (RawFamiliarFriendsFragment) aSListenerS26S0100000_38.l0;
            rawFamiliarFriendsFragment.vV(rawFamiliarFriendsFragment.H);
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        AppCompatEditText appCompatEditText = ((RawFamiliarFriendsFragment) aSListenerS26S0100000_38.l0).H;
        if (appCompatEditText != null && appCompatEditText.isFocused()) {
            RawFamiliarFriendsFragment rawFamiliarFriendsFragment = (RawFamiliarFriendsFragment) aSListenerS26S0100000_38.l0;
            rawFamiliarFriendsFragment.vV(rawFamiliarFriendsFragment.H);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1758230vkI value = ((UnreadRecentUpdateActivity) aSListenerS26S0100000_38.l0).Y3().a.getValue();
        if (value != null && (numValueOf = Integer.valueOf(value.LIZ)) != null) {
            if (numValueOf.intValue() == 1) {
                ((UnreadRecentUpdateActivity) aSListenerS26S0100000_38.l0).Y3().Yk1(0);
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            AppCompatEditText appCompatEditText = ((UnreadRecentUpdateActivity) aSListenerS26S0100000_38.l0).q;
            if (appCompatEditText != null) {
                appCompatEditText.setCursorVisible(false);
            }
            AppCompatEditText appCompatEditText2 = ((UnreadRecentUpdateActivity) aSListenerS26S0100000_38.l0).q;
            if (appCompatEditText2 != null) {
                appCompatEditText2.clearFocus();
            }
            UnreadRecentUpdateActivity unreadRecentUpdateActivity = (UnreadRecentUpdateActivity) aSListenerS26S0100000_38.l0;
            C1220130hkO.LIZJ(unreadRecentUpdateActivity, unreadRecentUpdateActivity._$_findCachedViewById(R.id.sv9));
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SelfFollowerRelationSearchState value = ((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).SV().p.getValue();
        if (value != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null) {
            if (numValueOf.intValue() == 1) {
                ((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).SV().Bl1(0);
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            AppCompatEditText appCompatEditText = ((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).Q;
            if (appCompatEditText != null) {
                appCompatEditText.setCursorVisible(false);
            }
            AppCompatEditText appCompatEditText2 = ((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).Q;
            if (appCompatEditText2 != null) {
                appCompatEditText2.clearFocus();
            }
            C1220130hkO.LIZJ(((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).getActivity(), ((SelfFollowerRelationFragment) aSListenerS26S0100000_38.l0).Q);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SelfFollowingRelationSearchState value = ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).TV().f10248m.getValue();
        if (value != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null) {
            if (numValueOf.intValue() == 1) {
                ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).TV().Bl1(0);
            } else if (numValueOf.intValue() == 2) {
                AppCompatEditText appCompatEditText = ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).F;
                if (appCompatEditText != null) {
                    appCompatEditText.setCursorVisible(false);
                }
                AppCompatEditText appCompatEditText2 = ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).F;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.clearFocus();
                }
                C1220130hkO.LIZJ(((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).getActivity(), ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).F);
            }
        }
        if (i == 0) {
            ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).CW("scroll_stop");
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            String string = ((MiniGameNormalSection) aSListenerS26S0100000_38.l0).i.getText().toString();
            Integer num = ((MiniGameNormalSection) aSListenerS26S0100000_38.l0).c;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_play_game");
            eventMapBuilderNewBuilder.appendParam("module_name", string);
            eventMapBuilderNewBuilder.appendParam("section_index", num);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_module_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "mpScroll", "(Ljava/lang/String;Ljava/lang/Integer;)V", "0");
        }
    }

    public static final void onScrolled$1(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C10PQ) aSListenerS26S0100000_38.l0).ZV();
    }

    public static final void onScrolled$2(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((SelfFollowingRelationFragment) aSListenerS26S0100000_38.l0).zW();
    }

    public static final void onScrolled$6(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C10CQ) aSListenerS26S0100000_38.l0).LIZIZ();
    }

    public static final void onScrolled$5(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i != 0 && (function0 = ((C10DW) aSListenerS26S0100000_38.l0).f) != null) {
            function0.invoke();
        }
    }

    public static final void onScrolled$0(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        super.onScrolled(recyclerView, i, i2);
        RecyclerView recyclerView2 = ((C10HT) aSListenerS26S0100000_38.l0).l;
        if (recyclerView2 != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            if (((C10HT) aSListenerS26S0100000_38.l0).getUserVisibleHint() && (layoutManager instanceof LinearLayoutManager) && (iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) > 0) {
                ((C10HT) aSListenerS26S0100000_38.l0).x = iFindLastVisibleItemPosition + 1;
            }
        }
    }

    public static final void onScrolled$4(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC19416410r1 interfaceC19416410r1 = ((CardEntryServiceManagePage) aSListenerS26S0100000_38.l0).r;
        if (interfaceC19416410r1 != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            int iFindLastVisibleItemPosition = -1;
            if (linearLayoutManager != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            }
            interfaceC19416410r1.LIZ(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
    }

    public static final void onScrolled$3(ASListenerS26S0100000_38 aSListenerS26S0100000_38, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        View viewFindViewByPosition;
        int iRoundToInt;
        int iRoundToInt2;
        InterfaceC19416410r1 interfaceC19416410r1;
        LinearLayoutManager linearLayoutManager2;
        int iFindFirstVisibleItemPosition2;
        LinearLayoutManager linearLayoutManager3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && layoutManager2 != null && (viewFindViewByPosition = layoutManager2.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
            if (iFindFirstVisibleItemPosition > 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            float left = (viewFindViewByPosition.getLeft() - iRoundToInt) * 1.0f;
            int width = viewFindViewByPosition.getWidth();
            if (iFindFirstVisibleItemPosition > 0) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt2 = 0;
            }
            float f = left / (width + iRoundToInt2);
            C10IR c10ir = ((CardEntryServiceManagePage) aSListenerS26S0100000_38.l0).d;
            if (c10ir != null) {
                c10ir.c.setValue(new C0BRV(iFindFirstVisibleItemPosition, f));
            }
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = ((CardEntryServiceManagePage) aSListenerS26S0100000_38.l0).n;
            if (pageVisibleChangedEvent != null && pageVisibleChangedEvent.isVisible() && (interfaceC19416410r1 = ((CardEntryServiceManagePage) aSListenerS26S0100000_38.l0).q) != null) {
                RecyclerView.LayoutManager layoutManager3 = recyclerView.getLayoutManager();
                if (layoutManager3 instanceof LinearLayoutManager) {
                    linearLayoutManager2 = (LinearLayoutManager) layoutManager3;
                } else {
                    linearLayoutManager2 = null;
                }
                int iFindLastVisibleItemPosition = -1;
                if (linearLayoutManager2 != null) {
                    iFindFirstVisibleItemPosition2 = linearLayoutManager2.findFirstVisibleItemPosition();
                } else {
                    iFindFirstVisibleItemPosition2 = -1;
                }
                RecyclerView.LayoutManager layoutManager4 = recyclerView.getLayoutManager();
                if ((layoutManager4 instanceof LinearLayoutManager) && (linearLayoutManager3 = (LinearLayoutManager) layoutManager4) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager3.findLastVisibleItemPosition();
                }
                interfaceC19416410r1.LIZ(iFindFirstVisibleItemPosition2, iFindLastVisibleItemPosition);
            }
        }
    }
}
