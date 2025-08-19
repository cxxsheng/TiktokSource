package com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment;

import X.AbstractC19783912Ly;
import X.C055R;
import X.C0C58;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C310300BzF;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS69S0101000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes23.dex */
public final class AudienceInputReasonFragment extends CommonBottomDialog {
    public static final C055R Companion = new Object() { // from class: X.055R
    };
    public CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public IRoom room;
    public String toast;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39bb;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final String getToast() {
        return this.toast;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onAttachedToWindow();
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setGravity(80);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setSoftInputMode(16);
            }
            Window window6 = getWindow();
            if (window6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window6, 1024);
            }
        }
    }

    public final void submit() {
        String str;
        boolean z;
        long id;
        String string;
        if (((EditText) findViewById(R.id.f_1_res_0x7f0a2c86)).getText().length() < 5) {
            ToastUtil.centerToast(R.string.__res_0x7f119ca5);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ca5);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            C310300BzF.LIZLLL(strLJJIII);
            return;
        }
        HashMap map = new HashMap();
        if (C310300BzF.LJFF()) {
            str = "radio";
        } else {
            str = "audience";
        }
        map.put("function_type", str);
        C310300BzF.LJIIJ(map);
        String str2 = C0C58.LJIIL().LJJIIZI;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            map.put("button_type", "submit");
        } else {
            map.put("button_type", "resubmit");
        }
        map.put("connect_type", "apply");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_application_submit_click", map, IRoom.class, C274780Aj3.class);
        C0C58.LJIIL().LJJIIZI = ((EditText) findViewById(R.id.f_1_res_0x7f0a2c86)).getText().toString();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom = this.room;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        Editable text = ((EditText) findViewById(R.id.f_1_res_0x7f0a2c86)).getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        Single<AbstractC19783912Ly> singleUpdateApplyReason = linkAudienceApi.updateApplyReason(id, currentScene, 1, string);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleUpdateApplyReason.compose(new C945080aal()).subscribe(new AConsumerS69S0101000_2(this, currentScene, 1), new AConsumerS90S0100000_2(this, 13));
        if (disposableSubscribe != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setRoom(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.room = iRoom;
    }

    public final boolean onEnter(int i) {
        if (i == 66) {
            submit();
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        String str = C0C58.LJIIL().LJJIIZI;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ((TextView) findViewById(R.id.b_i_res_0x7f0a12b0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cc3));
            this.toast = C1621630sBy.LJJIII(R.string.__res_0x7f119ca2);
        }
        ((TextView) findViewById(R.id.f_1_res_0x7f0a2c86)).setText(str);
        ((EditText) findViewById(R.id.f_1_res_0x7f0a2c86)).setSelection(str.length());
        ((TextView) findViewById(R.id.f_1_res_0x7f0a2c86)).setFilters(new InputFilter[]{((TextView) findViewById(R.id.f_1_res_0x7f0a2c86)).getFilters()[0], new InputFilter() { // from class: X.055S
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                String string;
                String strReplace$default;
                if (charSequence != null && (string = charSequence.toString()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\n", "", false, 4, (Object) null)) != null) {
                    return strReplace$default;
                }
                return "";
            }
        }});
        ((TextView) findViewById(R.id._1iu_res_0x7f0ab322)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b27, String.valueOf(str.length())));
        ((TextView) findViewById(R.id.f_1_res_0x7f0a2c86)).addTextChangedListener(new TextWatcherAdapter() { // from class: X.055T
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int length;
                super.onTextChanged(charSequence, i, i2, i3);
                Editable text = ((EditText) this.a.findViewById(R.id.f_1_res_0x7f0a2c86)).getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                ((TextView) this.a.findViewById(R.id._1iu_res_0x7f0ab322)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b27, Integer.valueOf(length)));
                if (length >= 25) {
                    ((TextView) this.a.findViewById(R.id._1iu_res_0x7f0ab322)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE3824"));
                } else {
                    ((TextView) this.a.findViewById(R.id._1iu_res_0x7f0ab322)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                }
                if (length >= 5) {
                    this.a.findViewById(R.id.b_i_res_0x7f0a12b0).setBackgroundResource(R.drawable.__res_0x7f08633b);
                } else {
                    this.a.findViewById(R.id.b_i_res_0x7f0a12b0).setBackgroundResource(R.drawable.__res_0x7f086312);
                }
            }
        });
        findViewById(R.id.f_1_res_0x7f0a2c86).setOnKeyListener(new View.OnKeyListener() { // from class: X.055Q
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return this.a.onEnter(i);
            }
        });
        if (str.length() >= 5) {
            findViewById(R.id.b_i_res_0x7f0a12b0).setBackgroundResource(R.drawable.__res_0x7f08633b);
        } else {
            findViewById(R.id.b_i_res_0x7f0a12b0).setBackgroundResource(R.drawable.__res_0x7f086312);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b_i_res_0x7f0a12b0), new ACListenerS40S0100000_2(this, 381));
        InputMethodUtil.showImm((EditText) findViewById(R.id.f_1_res_0x7f0a2c86));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceInputReasonFragment(Context context, DataCenter dataCenter, IRoom room) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        this.dataCenter = dataCenter;
        this.room = room;
        this.compositeDisposable = new CompositeDisposable();
        this.toast = C1621630sBy.LJJIII(R.string.__res_0x7f119ca4);
    }
}
