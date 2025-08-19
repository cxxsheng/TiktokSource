package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.05Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1393005Qn extends WindowSearchBasePresenter {
    public WindowSearchViewModel b;
    public EditText c;
    public ImageView d;
    public ImageView e;
    public View f;
    public boolean g;

    @Override // com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        EditText editText = this.c;
        if (editText != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.052r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText2 = this.a.c;
                    if (editText2 != null) {
                        editText2.requestFocus();
                    }
                    QContext qContext = this.a.getQContext();
                    FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                    if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                        fragmentActivityFindFragmentActivity = qContext.activity();
                    }
                    Intrinsics.checkNotNull(fragmentActivityFindFragmentActivity, "null cannot be cast to non-null type android.app.Activity");
                    Object systemService = fragmentActivityFindFragmentActivity.getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).showSoftInput(this.a.c, 0);
                }
            }, 300L);
        }
    }

    public final void U(WindowSearchBasePresenter.SearchMode searchMode) {
        CharSequence hint;
        Editable text;
        WindowSearchViewModel windowSearchViewModel = this.b;
        WindowSearchViewModel windowSearchViewModel2 = null;
        if (windowSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel = null;
        }
        QLiveData<String> qLiveData = windowSearchViewModel.d;
        EditText editText = this.c;
        if (editText != null) {
            hint = editText.getHint();
        } else {
            hint = null;
        }
        qLiveData.setValue(String.valueOf(hint));
        WindowSearchViewModel windowSearchViewModel3 = this.b;
        if (windowSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel3 = null;
        }
        QLiveData<String> qLiveData2 = windowSearchViewModel3.e;
        EditText editText2 = this.c;
        if (editText2 != null) {
            text = editText2.getText();
        } else {
            text = null;
        }
        qLiveData2.setValue(String.valueOf(text));
        WindowSearchViewModel windowSearchViewModel4 = this.b;
        if (windowSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            windowSearchViewModel2 = windowSearchViewModel4;
        }
        windowSearchViewModel2.c.setHistory(false);
        T(searchMode);
    }

    @Override // com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onBind(qModel);
        this.b = (WindowSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), WindowSearchViewModel.class);
        this.d = (ImageView) getQuery().find(R.id.eh7).view();
        this.e = (ImageView) getQuery().find(R.id.eh6).view();
        this.f = getQuery().find(R.id.eh8).view();
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        ImageView imageView2 = this.d;
        WindowSearchViewModel windowSearchViewModel = null;
        if (imageView2 != null) {
            layoutParams = imageView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(C357840Dtj.LIZIZ(8));
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 977));
        }
        ImageView imageView4 = this.e;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 978));
        }
        EditText editText = (EditText) getQuery().find(R.id.eh__res_0x7f0a21b5).view();
        this.c = editText;
        if (editText != null) {
            editText.setHint(ResUtilKt.getString(R.string.__res_0x7f1118fe));
        }
        EditText editText2 = this.c;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.05Qm
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    int length;
                    EditText editText3 = this.a.c;
                    if (editText3 != null) {
                        Editable text = editText3.getText();
                        if (text != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        editText3.setSelection(length);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    ImageView imageView5;
                    ImageView imageView6;
                    ImageView imageView7;
                    if (!TextUtils.isEmpty(charSequence) && (imageView7 = this.a.d) != null && imageView7.getVisibility() == 8) {
                        ImageView imageView8 = this.a.d;
                        if (imageView8 != null) {
                            imageView8.setVisibility(0);
                        }
                    } else if (TextUtils.isEmpty(charSequence) && (imageView5 = this.a.d) != null && imageView5.getVisibility() == 0 && (imageView6 = this.a.d) != null) {
                        imageView6.setVisibility(8);
                    }
                    String strValueOf = String.valueOf(charSequence);
                    WindowSearchViewModel windowSearchViewModel2 = this.a.b;
                    WindowSearchViewModel windowSearchViewModel3 = null;
                    if (windowSearchViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        windowSearchViewModel2 = null;
                    }
                    if (!Intrinsics.areEqual(strValueOf, windowSearchViewModel2.e.getValue())) {
                        C1393005Qn c1393005Qn = this.a;
                        c1393005Qn.g = true;
                        WindowSearchViewModel windowSearchViewModel4 = c1393005Qn.b;
                        if (windowSearchViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            windowSearchViewModel4 = null;
                        }
                        windowSearchViewModel4.e.setValue(String.valueOf(charSequence));
                    }
                    WindowSearchViewModel windowSearchViewModel5 = this.a.b;
                    if (windowSearchViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        windowSearchViewModel3 = windowSearchViewModel5;
                    }
                    windowSearchViewModel3.k.getClass();
                }
            });
        }
        EditText editText3 = this.c;
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05Qo
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 3) {
                        this.a.U(WindowSearchBasePresenter.SearchMode.KEYBOARD);
                        return true;
                    }
                    return false;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.eic).view(), new ACListenerS40S0100000_2(this, 979));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.eia).view(), new ACListenerS40S0100000_2(this, 980));
        WindowSearchViewModel windowSearchViewModel2 = this.b;
        if (windowSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel2 = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(windowSearchViewModel2.c.getEntranceInfo());
        WindowSearchViewModel windowSearchViewModel3 = this.b;
        if (windowSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel3 = null;
        }
        Pair[] pairArr = new Pair[4];
        String shopId = windowSearchViewModel3.c.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        pairArr[0] = TuplesKt.to("shop_id", shopId);
        pairArr[1] = TuplesKt.to("category", "umeng");
        pairArr[2] = TuplesKt.to("anchor_id", windowSearchViewModel3.c.getAnchorId());
        pairArr[3] = TuplesKt.to("room_id", windowSearchViewModel3.c.getRoomId());
        C0DTW.LJ("othershow", "shop", "search_middle_ad", MapsKt__MapsKt.mutableMapOf(pairArr), jSONObjectOrNull);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        WindowSearchViewModel windowSearchViewModel4 = this.b;
        if (windowSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel4 = null;
        }
        windowSearchViewModel4.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 65));
        WindowSearchViewModel windowSearchViewModel5 = this.b;
        if (windowSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            windowSearchViewModel = windowSearchViewModel5;
        }
        windowSearchViewModel.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 66));
    }
}
