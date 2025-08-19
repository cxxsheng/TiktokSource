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
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.05Qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1393305Qq extends ShopSearchBasePresenter {
    public ShopSearchViewModel b;
    public EditText c;
    public ImageView d;
    public ImageView e;
    public View f;
    public boolean g;

    @Override // com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        EditText editText = this.c;
        if (editText != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.052s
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

    public final void U(ShopSearchBasePresenter.SearchMode searchMode) {
        CharSequence hint;
        Editable text;
        ShopSearchViewModel shopSearchViewModel = this.b;
        ShopSearchViewModel shopSearchViewModel2 = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        QLiveData<String> qLiveData = shopSearchViewModel.d;
        EditText editText = this.c;
        if (editText != null) {
            hint = editText.getHint();
        } else {
            hint = null;
        }
        qLiveData.setValue(String.valueOf(hint));
        ShopSearchViewModel shopSearchViewModel3 = this.b;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        QLiveData<String> qLiveData2 = shopSearchViewModel3.e;
        EditText editText2 = this.c;
        if (editText2 != null) {
            text = editText2.getText();
        } else {
            text = null;
        }
        qLiveData2.setValue(String.valueOf(text));
        ShopSearchViewModel shopSearchViewModel4 = this.b;
        if (shopSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopSearchViewModel2 = shopSearchViewModel4;
        }
        shopSearchViewModel2.c.setHistory(false);
        T(searchMode);
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String string;
        SearchSuggestWord searchSuggestWord;
        super.onBind(qModel);
        this.b = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
        this.d = (ImageView) getQuery().find(R.id.eh7).view();
        this.e = (ImageView) getQuery().find(R.id.eh6).view();
        this.f = getQuery().find(R.id.eh8).view();
        ShopSearchViewModel shopSearchViewModel = null;
        if (!ECAppInfoService.INSTANCE.isSaas()) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ImageView imageView3 = this.d;
            if (imageView3 != null) {
                layoutParams = imageView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(C357840Dtj.LIZIZ(8));
            }
        }
        ImageView imageView4 = this.d;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 920));
        }
        ImageView imageView5 = this.e;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS40S0100000_2(this, 921));
        }
        this.c = (EditText) getQuery().find(R.id.eh__res_0x7f0a21b5).view();
        ShopSearchViewModel shopSearchViewModel2 = this.b;
        if (shopSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel2 = null;
        }
        List<SearchSuggestWord> searchSuggestWords = shopSearchViewModel2.c.getSearchSuggestWords();
        if (searchSuggestWords != null && (searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) searchSuggestWords)) != null) {
            string = searchSuggestWord.getWord();
        } else {
            string = null;
        }
        EditText editText = this.c;
        if (editText != null) {
            if (string == null || string.length() == 0) {
                string = ResUtilKt.getString(R.string.__res_0x7f111901);
            }
            editText.setHint(string);
        }
        EditText editText2 = this.c;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.05Qr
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
                    ImageView imageView6;
                    ImageView imageView7;
                    ImageView imageView8;
                    if (!TextUtils.isEmpty(charSequence) && (imageView8 = this.a.d) != null && imageView8.getVisibility() == 8) {
                        ImageView imageView9 = this.a.d;
                        if (imageView9 != null) {
                            imageView9.setVisibility(0);
                        }
                    } else if (TextUtils.isEmpty(charSequence) && (imageView6 = this.a.d) != null && imageView6.getVisibility() == 0 && (imageView7 = this.a.d) != null) {
                        imageView7.setVisibility(8);
                    }
                    String strValueOf = String.valueOf(charSequence);
                    ShopSearchViewModel shopSearchViewModel3 = this.a.b;
                    ShopSearchViewModel shopSearchViewModel4 = null;
                    if (shopSearchViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel3 = null;
                    }
                    if (!Intrinsics.areEqual(strValueOf, shopSearchViewModel3.e.getValue())) {
                        C1393305Qq c1393305Qq = this.a;
                        c1393305Qq.g = true;
                        ShopSearchViewModel shopSearchViewModel5 = c1393305Qq.b;
                        if (shopSearchViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            shopSearchViewModel5 = null;
                        }
                        shopSearchViewModel5.e.setValue(String.valueOf(charSequence));
                    }
                    ShopSearchViewModel shopSearchViewModel6 = this.a.b;
                    if (shopSearchViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        shopSearchViewModel4 = shopSearchViewModel6;
                    }
                    shopSearchViewModel4.l.LIZ = i + i3;
                }
            });
        }
        EditText editText3 = this.c;
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05Qs
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 3) {
                        this.a.U(ShopSearchBasePresenter.SearchMode.KEYBOARD);
                        return true;
                    }
                    return false;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.eic).view(), new ACListenerS40S0100000_2(this, 922));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.eia).view(), new ACListenerS40S0100000_2(this, 923));
        ShopSearchViewModel shopSearchViewModel3 = this.b;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(shopSearchViewModel3.c.getEntranceInfo());
        ShopSearchViewModel shopSearchViewModel4 = this.b;
        if (shopSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel4 = null;
        }
        C0NU4.LJ("othershow", "shop", "search_middle_ad", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("shop_id", shopSearchViewModel4.c.getShopId()), TuplesKt.to("category", "umeng"), TuplesKt.to("anchor_id", shopSearchViewModel4.c.getAnchorId()), TuplesKt.to("room_id", shopSearchViewModel4.c.getRoomId())), jSONObjectOrNull);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        ShopSearchViewModel shopSearchViewModel5 = this.b;
        if (shopSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel5 = null;
        }
        shopSearchViewModel5.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 62));
        ShopSearchViewModel shopSearchViewModel6 = this.b;
        if (shopSearchViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel6 = null;
        }
        shopSearchViewModel6.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 63));
        ShopSearchViewModel shopSearchViewModel7 = this.b;
        if (shopSearchViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel7 = null;
        }
        shopSearchViewModel7.f.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 64));
        ShopSearchViewModel shopSearchViewModel8 = this.b;
        if (shopSearchViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel8 = null;
        }
        QLiveData<String> qLiveData = shopSearchViewModel8.d;
        ShopSearchViewModel shopSearchViewModel9 = this.b;
        if (shopSearchViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel9 = null;
        }
        qLiveData.setValue(shopSearchViewModel9.c.getSearchHint());
        ShopSearchViewModel shopSearchViewModel10 = this.b;
        if (shopSearchViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel10 = null;
        }
        QLiveData<String> qLiveData2 = shopSearchViewModel10.f;
        ShopSearchViewModel shopSearchViewModel11 = this.b;
        if (shopSearchViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopSearchViewModel = shopSearchViewModel11;
        }
        qLiveData2.setValue(shopSearchViewModel.c.getInitSearchText());
    }
}
