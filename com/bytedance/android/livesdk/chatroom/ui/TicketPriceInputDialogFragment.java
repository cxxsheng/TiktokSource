package com.bytedance.android.livesdk.chatroom.ui;

import X.C071K;
import X.C071L;
import X.C1289904uU;
import X.C1290404uZ;
import X.C1303204wd;
import X.C1582890rBU;
import X.C2359291HGy;
import X.InterfaceC1290304uY;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.ui.TicketPriceInputDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class TicketPriceInputDialogFragment extends DialogFragment implements SceneInterface {
    public static final C1290404uZ Companion = new Object() { // from class: X.04uZ
    };
    public static final String TAG = "TicketPriceInputDialogFragment";
    public InterfaceC1290304uY callback;
    public EditText editTextView;
    public View emptyView;
    public String initInputValue;
    public View inputFinishView;
    public String params;
    public List<String> prices;
    public RecyclerView recommendPriceList;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/TicketPriceInputDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TicketPriceInputDialogFragment";
    }

    private final void hideSoftKeyBoard() {
        if (this.editTextView == null) {
            C1582890rBU.LIZIZ("hide key board return, edit text view null");
        } else {
            C1303204wd.LIZ(getContext(), this.editTextView);
        }
    }

    private final void initRecommendPriceList() {
        RecyclerView recyclerView = this.recommendPriceList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.recommendPriceList;
        if (recyclerView2 != null) {
            final List<String> list = this.prices;
            recyclerView2.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(list, this) { // from class: X.04sg
                public final List<String> a;
                public final TicketPriceInputDialogFragment b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    List<String> list2 = this.a;
                    if (list2 != null) {
                        return list2.size();
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    String str;
                    List<String> list2 = this.a;
                    if (list2 != null) {
                        str = list2.get(i);
                    } else {
                        str = null;
                    }
                    return !TextUtils.equals(str, "recommend_price_tag") ? 1 : 0;
                }

                {
                    this.a = list;
                    this.b = this;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    ViewOnClickListenerC1264504qO viewOnClickListenerC1264504qO;
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    String str = null;
                    if ((viewHolder instanceof ViewOnClickListenerC1264504qO) && (viewOnClickListenerC1264504qO = (ViewOnClickListenerC1264504qO) viewHolder) != null) {
                        List<String> list2 = this.a;
                        if (list2 != null) {
                            str = list2.get(i);
                        }
                        viewOnClickListenerC1264504qO.b.setText(str);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewOnClickListenerC1264504qO.itemView, viewOnClickListenerC1264504qO);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i == 0) {
                        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d40ae, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.04sh
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                            }
                        };
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d40af, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new ViewOnClickListenerC1264504qO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EditText editText = this.editTextView;
        if (editText != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.04uW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText2 = this.a.editTextView;
                    if (editText2 != null) {
                        editText2.requestFocus();
                    }
                }
            }, 100L);
        }
    }

    public final void showSoftKeyBoard() {
        if (this.editTextView == null) {
            C1582890rBU.LIZIZ("show key board return, edit text view null");
        } else {
            C1303204wd.LIZIZ(getContext(), this.editTextView);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(0, R.style.__res_0x7f12031e);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC1290304uY interfaceC1290304uY = this.callback;
        if (interfaceC1290304uY != null) {
            interfaceC1290304uY.LIZ();
        }
    }

    private final void setStatusBarTransparent(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        C071L c071l = C071K.LIZJ;
        c071l.LIZ();
        c071l.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
        c071l.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            setStatusBarTransparent(window);
        }
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        int length;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(ScreenUtils.getPortraitWidth(), ScreenUtils.getPortraitHeight()));
        this.emptyView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83);
        this.inputFinishView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lxo);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edit_text);
        this.editTextView = editText;
        String str = this.initInputValue;
        if (str != null) {
            if (editText != null) {
                editText.setText(str);
            }
            EditText editText2 = this.editTextView;
            if (editText2 != null) {
                Editable text = editText2.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                editText2.setSelection(length);
            }
        }
        EditText editText3 = this.editTextView;
        if (editText3 != null) {
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04uV
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    final TicketPriceInputDialogFragment ticketPriceInputDialogFragment = this.a;
                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.04uX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ticketPriceInputDialogFragment.showSoftKeyBoard();
                        }
                    }, 100L);
                    view2.setOnFocusChangeListener(null);
                }
            });
        }
        this.recommendPriceList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vmb);
        View view2 = this.inputFinishView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 615));
        }
        View view3 = this.emptyView;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 616));
        }
    }

    public final void showDialog(Context context) {
        FragmentActivity fragmentActivity;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show dialog ");
        sb.append(hashCode());
        sb.append(", context ");
        sb.append(context);
        ALogger.i(str, StringBuilderCache.release(sb));
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            show(fragmentActivity.getSupportFragmentManager(), getTag());
            C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_activity_price_filling_shortcut_panel_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", "direct_shoot"), TuplesKt.to("live_type", "video_live")), Room.class);
        }
    }

    public final void dismissInputDialog(String str, boolean z) {
        InterfaceC1290304uY interfaceC1290304uY = this.callback;
        if (interfaceC1290304uY != null) {
            interfaceC1290304uY.LJ(str, z);
        }
        hideSoftKeyBoard();
        dismissAllowingStateLoss();
    }

    public final void setData(String str, InterfaceC1290304uY interfaceC1290304uY) {
        String strLIZIZ;
        List<String> listEmptyList;
        this.params = str;
        this.callback = interfaceC1290304uY;
        Gson gson = GsonHelper.get();
        if (str == null) {
            str = "";
        }
        C1289904uU c1289904uU = (C1289904uU) GsonProtectorUtils.fromJson(gson, str, C1289904uU.class);
        String strLIZIZ2 = null;
        if (c1289904uU != null) {
            strLIZIZ = c1289904uU.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            if (c1289904uU != null) {
                strLIZIZ2 = c1289904uU.LIZIZ();
            }
            this.initInputValue = strLIZIZ2;
        }
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("recommend_price_tag");
        this.prices = listMutableListOf;
        if (listMutableListOf != null) {
            if (c1289904uU == null || (listEmptyList = c1289904uU.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            listMutableListOf.addAll(listEmptyList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d41a2, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initRecommendPriceList();
        setCancelable(true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
