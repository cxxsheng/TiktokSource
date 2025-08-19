package Y;

import X.C1722340uoP;
import X.C1900440zRf;
import X.C557370Lmm;
import X.C565530Lzw;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ShowGuideComponent;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlayListMiniLunaGuideUseFragment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMEditPreviewAdapter;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.bar.ShareActionBar;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ASListenerS6S0100000_13 extends RecyclerView.OnScrollListener {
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
            case 4:
            case 7:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
            case 3:
            case 6:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$4(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS6S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$5(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((ShareActionBar) aSListenerS6S0100000_13.l0).LIZJ();
    }

    public static final void onScrollStateChanged$1(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C2AcViewModel c2AcViewModel = (C2AcViewModel) ((ShowGuideComponent) aSListenerS6S0100000_13.l0).b.getValue();
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.g) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C557370Lmm c557370Lmm = (C557370Lmm) aSListenerS6S0100000_13.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c557370Lmm.LIZJ = z;
    }

    public static final void onScrollStateChanged$3(ASListenerS6S0100000_13 aSListenerS6S0100000_13, final RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        View view = ((MLTopEntranceComponent) aSListenerS6S0100000_13.l0).LJJIJ().LIZ;
        if (view != null) {
            final MLTopEntranceComponent mLTopEntranceComponent = (MLTopEntranceComponent) aSListenerS6S0100000_13.l0;
            if (i == 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Le6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (recyclerView.computeVerticalScrollOffset() == 0) {
                            mLTopEntranceComponent.LJJIIZI("auto");
                            MLTopEntranceComponent mLTopEntranceComponent2 = mLTopEntranceComponent;
                            mLTopEntranceComponent2.e = 0;
                            View view2 = mLTopEntranceComponent2.LJJIJ().LIZ;
                            if (view2 != null) {
                                view2.setTranslationY(0.0f);
                            }
                        }
                    }
                });
            }
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i) {
        int itemCount;
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Integer numValueOf = null;
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                numValueOf = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition());
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            int i2 = itemCount - 1;
            if (numValueOf != null && numValueOf.intValue() == i2 && !recyclerView.canScrollHorizontally(1) && !((C565530Lzw) aSListenerS6S0100000_13.l0).LIZIZ.hasNext() && (iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ((C565530Lzw) aSListenerS6S0100000_13.l0).LIZ, "已经滑动到最后一张了", null, null, 0, true, null, false, 220, null)) != null) {
                iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
            }
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            IMEditPreviewAdapter iMEditPreviewAdapter = (IMEditPreviewAdapter) aSListenerS6S0100000_13.l0;
            iMEditPreviewAdapter.getClass();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) >= 0 && iFindFirstVisibleItemPosition < iMEditPreviewAdapter.getData().size()) {
                IMMediaEditViewModel iMMediaEditViewModel = iMEditPreviewAdapter.a;
                MediaModel mediaModel = iMEditPreviewAdapter.getData().get(iFindFirstVisibleItemPosition);
                if (mediaModel != null) {
                    if (iMMediaEditViewModel.El1().getValue() != mediaModel) {
                        iMMediaEditViewModel.El1().postValue(mediaModel);
                        return;
                    }
                    return;
                }
                iMMediaEditViewModel.getClass();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$2(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1722340uoP) aSListenerS6S0100000_13.l0).LIZIZ();
    }

    public static final void onScrolled$1(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        String strLJI;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            DailyPlayListMiniLunaGuideUseFragment dailyPlayListMiniLunaGuideUseFragment = (DailyPlayListMiniLunaGuideUseFragment) aSListenerS6S0100000_13.l0;
            if (linearLayoutManager.findFirstVisibleItemPosition() != 0) {
                TextView textView = dailyPlayListMiniLunaGuideUseFragment.y;
                if (textView != null) {
                    String strLJI2 = C1900440zRf.LJI(R.string.__res_0x7f116813, "我");
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null) {
                        String strLIZIZ = UserNameUtils.LIZIZ(curUser, "");
                        if (strLIZIZ.length() <= 0 || (strLJI = C1900440zRf.LJI(R.string.__res_0x7f116813, strLIZIZ)) == null) {
                            strLJI = strLJI2;
                        }
                        if (textView.getPaint().measureText(strLJI) <= textView.getMeasuredWidth()) {
                            strLJI2 = strLJI;
                        }
                    }
                    textView.setText(strLJI2);
                }
                TextView textView2 = dailyPlayListMiniLunaGuideUseFragment.y;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView3 = dailyPlayListMiniLunaGuideUseFragment.y;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
        }
    }

    public static final void onScrolled$3(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((MLTopEntranceComponent) aSListenerS6S0100000_13.l0).LJJIJ().LIZ != null) {
            MLTopEntranceComponent mLTopEntranceComponent = (MLTopEntranceComponent) aSListenerS6S0100000_13.l0;
            if (i2 == 0 && recyclerView.computeVerticalScrollOffset() == 0) {
                mLTopEntranceComponent.e = 0;
                View view = mLTopEntranceComponent.LJJIJ().LIZ;
                if (view != null) {
                    view.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            int i3 = mLTopEntranceComponent.e - i2;
            mLTopEntranceComponent.e = i3;
            if (i3 > 0) {
                mLTopEntranceComponent.e = 0;
                return;
            }
            if (!mLTopEntranceComponent.g) {
                return;
            }
            if (Math.abs(i3) <= mLTopEntranceComponent.f) {
                View view2 = mLTopEntranceComponent.LJJIJ().LIZ;
                if (view2 != null) {
                    view2.setTranslationY(mLTopEntranceComponent.e);
                    return;
                }
                return;
            }
            View view3 = mLTopEntranceComponent.LJJIJ().LIZ;
            if (view3 == null) {
                return;
            }
            view3.setTranslationY(-mLTopEntranceComponent.f);
        }
    }

    public static final void onScrolled$4(ASListenerS6S0100000_13 aSListenerS6S0100000_13, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 <= 0) {
            if (!recyclerView.canScrollVertically(-1)) {
                ((C2Feed) aSListenerS6S0100000_13.l0).getStatus().getFeedAtTop().setValue(Boolean.TRUE);
            }
        } else {
            if (!((C2Feed) aSListenerS6S0100000_13.l0).getStatus().getFeedAtTop().getValue().booleanValue()) {
                return;
            }
            ((C2Feed) aSListenerS6S0100000_13.l0).getStatus().getFeedAtTop().setValue(Boolean.FALSE);
        }
    }
}
