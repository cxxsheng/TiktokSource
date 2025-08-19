package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0C7H;
import X.C0COV;
import X.C0CPD;
import X.C1621630sBy;
import X.C1631590sS2;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkAudienceInviteOpenCameraDialog extends LiveDialogFragment {
    public static final C0COV Companion = new Object() { // from class: X.0COV
    };
    public C0CPD mOnSelectListener;
    public Room mRoom;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public int mTimeDown = 9;

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final C0CPD getMOnSelectListener() {
        return this.mOnSelectListener;
    }

    public final Room getMRoom() {
        return this.mRoom;
    }

    public final int getMTimeDown() {
        return this.mTimeDown;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final boolean isGuestOnline() {
        return C0C7H.LJIIJ().LJIIL();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mCompositeDisposable.dispose();
        _$_clearFindViewByIdCache();
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public final void setMOnSelectListener(C0CPD c0cpd) {
        this.mOnSelectListener = c0cpd;
    }

    public final void setMRoom(Room room) {
        this.mRoom = room;
    }

    public final void setMTimeDown(int i) {
        this.mTimeDown = i;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0CPC
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ImageModel avatarMedium;
        User owner;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vui), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 462)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qm), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 463)));
        HSImageView hSImageView = (HSImageView) _$_findCachedViewById(R.id.kjk);
        Room room = this.mRoom;
        if (room != null && (owner = room.getOwner()) != null) {
            avatarMedium = owner.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        ImageLoader.LJIIIZ(hSImageView, avatarMedium, new LiveBlurProcessor(5));
        ViewOutlineProviderUtils.roundCorner(_$_findCachedViewById(R.id.kk5), UtilityKotlinExtentionsKt.LJIIJ(4));
        ((TextView) _$_findCachedViewById(R.id.vui)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cad, Integer.valueOf(this.mTimeDown)));
        this.mCompositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 464), 27)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 465), 228)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a88, viewGroup, false);
    }
}
