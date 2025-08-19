package Y;

import X.C1AXS;
import X.C2190841Ahz;
import X.InterfaceC2190961AiB;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.LongPressVHPresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2LPPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSwiper;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.SearchEditText;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView;
import com.ss.android.ugc.aweme.fund.transfer.widget.TransferSendAmountLayout;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.interaction.clonex.compose.LightInteractView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent;
import com.ss.android.ugc.incentive_social.sendgold.ui.CustomSendGoldFragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ATListenerS650S0100000_46 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS650S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$10(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) throws JSONException {
        ((MFTopTabComponent) aTListenerS650S0100000_46.l0).LLILLJJLI(view, motionEvent);
        return false;
    }

    public static final boolean onTouch$13(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((CustomSendGoldFragment) aTListenerS650S0100000_46.l0).hideSoftInput();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) throws JSONException {
        ((MFTopTabComponent) aTListenerS650S0100000_46.l0).LLILLJJLI(view, motionEvent);
        return false;
    }

    public static final boolean onTouch$0(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ((LongPressVHPresenter) aTListenerS650S0100000_46.l0).LJI().set((int) motionEvent.getX(), (int) motionEvent.getY());
            return false;
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        LightInteractView lightInteractView;
        if (motionEvent.getAction() == 0 && (lightInteractView = ((CloneXAvatarComposeActivity) aTListenerS650S0100000_46.l0).a) != null) {
            lightInteractView.LIZJ();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        SearchSwiper<UrlModel> searchSwiper = ((SearchPlayMusicCoverSwiperPresenter) aTListenerS650S0100000_46.l0).b;
        boolean z = false;
        if (searchSwiper != null) {
            Intrinsics.checkNotNull(motionEvent);
            if (searchSwiper.dispatchTouchEvent(motionEvent)) {
                z = true;
            }
        }
        return !z;
    }

    public static final boolean onTouch$3(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        SearchSwiper<UrlModel> searchSwiper = ((SearchPlayMusicCoverSwiperPresenter) aTListenerS650S0100000_46.l0).b;
        boolean z = false;
        if (searchSwiper != null) {
            Intrinsics.checkNotNull(motionEvent);
            if (searchSwiper.dispatchTouchEvent(motionEvent)) {
                z = true;
            }
        }
        return !z;
    }

    public static final boolean onTouch$5(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        SearchEditText searchEditText;
        if (motionEvent.getActionMasked() == 1 && (searchEditText = ((PlaylistAddSongFragment) aTListenerS650S0100000_46.l0).s) != null) {
            searchEditText.setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            PlaylistAddSongFragment playlistAddSongFragment = (PlaylistAddSongFragment) aTListenerS650S0100000_46.l0;
            SearchEditText searchEditText = playlistAddSongFragment.s;
            if (searchEditText != null) {
                searchEditText.setCursorVisible(false);
            }
            KeyboardUtils.dismissKeyboard(playlistAddSongFragment.s);
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            C2190841Ahz c2190841Ahz = (C2190841Ahz) aTListenerS650S0100000_46.l0;
            InterfaceC2190961AiB interfaceC2190961AiB = c2190841Ahz.a;
            if (interfaceC2190961AiB != null) {
                interfaceC2190961AiB.LLLLLLZZ(c2190841Ahz);
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ((C2LPPresenter) aTListenerS650S0100000_46.l0).LIZJ().x = (int) motionEvent.getRawX();
            ((C2LPPresenter) aTListenerS650S0100000_46.l0).LIZJ().y = (int) motionEvent.getRawY();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$12(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return false;
        }
        if (((AutoRefreshRecallComponent) aTListenerS650S0100000_46.l0).f > 0 && System.currentTimeMillis() - ((AutoRefreshRecallComponent) aTListenerS650S0100000_46.l0).f < PageSessionHandleDelay.DEFAULT) {
            return false;
        }
        ((AutoRefreshRecallComponent) aTListenerS650S0100000_46.l0).LJJIIJZLJL();
        return false;
    }

    public static final boolean onTouch$4(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) {
        RecyclerView recyclerView = ((PublishPlayListActivity) aTListenerS650S0100000_46.l0).f9577m;
        View view2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
            recyclerView = null;
        }
        if (recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY()) == null) {
            View view3 = ((PublishPlayListActivity) aTListenerS650S0100000_46.l0).n;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFlEmptyView");
            } else {
                view2 = view3;
            }
            view2.dispatchTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS650S0100000_46 aTListenerS650S0100000_46, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        TransferSendPanel transferSendPanel = (TransferSendPanel) aTListenerS650S0100000_46.l0;
        TransferSendAmountLayout transferSendAmountLayoutLJII = transferSendPanel.LJII();
        TalkbackKeyboardView keyboardView = (TalkbackKeyboardView) transferSendPanel.LJIILJJIL.getValue();
        transferSendAmountLayoutLJII.getClass();
        Intrinsics.checkNotNullParameter(keyboardView, "keyboardView");
        transferSendAmountLayoutLJII.LIZ().clearFocus();
        C1AXS c1axs = transferSendAmountLayoutLJII.LIZIZ;
        Context context = transferSendAmountLayoutLJII.LIZ.getContext();
        c1axs.getClass();
        C1AXS.LIZ(context, keyboardView);
        TransferSendPanel transferSendPanel2 = (TransferSendPanel) aTListenerS650S0100000_46.l0;
        transferSendPanel2.getClass();
        AhaUtil.Companion.getClass();
        KeyboardUtils.dismissKeyboard(transferSendPanel2.LJIIIZ());
        transferSendPanel2.LJIIIZ().clearFocus();
        return false;
    }
}
