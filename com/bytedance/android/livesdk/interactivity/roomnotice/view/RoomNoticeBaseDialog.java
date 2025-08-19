package com.bytedance.android.livesdk.interactivity.roomnotice.view;

import X.C1147504Uc;
import X.C1744906lg;
import X.C18346070j;
import X.InterfaceC1678106au;
import X.InterfaceC1745006lh;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class RoomNoticeBaseDialog extends DialogFragment implements View.OnClickListener {
    public static final C1744906lg Companion = new Object() { // from class: X.06lg
    };
    public static Pair<Long, String> savedContent = new Pair<>(0L, "");
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC1678106au<String> dialogCallback;
    public Room room;

    public final InterfaceC1678106au<String> getDialogCallback() {
        return null;
    }

    public abstract String getSavedContent();

    public final void setDialogCallback(InterfaceC1678106au<String> interfaceC1678106au) {
    }

    public final Room getRoom() {
        return this.room;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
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

    public final void updateSaveButtonStatus(boolean z) {
        String str;
        ((TextView) _$_findCachedViewById(R.id.sc__res_0x7f0a7973)).setEnabled(z);
        TextView textView = (TextView) _$_findCachedViewById(R.id.sc__res_0x7f0a7973);
        if (z) {
            str = "#FFF04142";
        } else {
            str = "#4CF04142";
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    public final void updateTips(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('/');
        sb.append(C1147504Uc.LIZ());
        ((TextView) _$_findCachedViewById(R.id.sdb)).setText(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.06lf] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.sbw), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.sc__res_0x7f0a7973), this);
        TextView textView = (TextView) _$_findCachedViewById(R.id.sb7);
        final ?? r0 = new InterfaceC1745006lh() { // from class: X.06lf
            @Override // X.InterfaceC1745006lh
            public final void LIZ() {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.LIZ.getContext(), "请勿输入表情字符", 0, false, false, 28, (Object) null);
            }
        };
        textView.setFilters(new C18346070j[]{new InputFilter(r0) { // from class: X.070j
            public final InterfaceC1745006lh a;
            public final Pattern b;

            {
                this.a = r0;
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", 66);
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                this.b = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
            }

            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                Object objCreateFailure;
                Object obj = null;
                try {
                    Matcher matcher = this.b.matcher(charSequence);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    if (matcher.find()) {
                        InterfaceC1745006lh interfaceC1745006lh = this.a;
                        if (interfaceC1745006lh != null) {
                            interfaceC1745006lh.LIZ();
                        }
                        objCreateFailure = "";
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.roo41.ut.emo13", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                    obj = objCreateFailure;
                }
                return (CharSequence) obj;
            }
        }});
        String savedContent2 = getSavedContent();
        ((TextView) _$_findCachedViewById(R.id.sb7)).setText(savedContent2);
        updateTips(savedContent2.length());
        if (((EditText) _$_findCachedViewById(R.id.sb7)).getText().toString().length() == 0) {
            updateSaveButtonStatus(false);
        }
        ((TextView) _$_findCachedViewById(R.id.sb7)).addTextChangedListener(new TextWatcher() { // from class: X.06le
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence != null) {
                    RoomNoticeBaseDialog roomNoticeBaseDialog = this.a;
                    if (charSequence.length() > C1147504Uc.LIZ()) {
                        int i4 = i + i3;
                        ((Editable) charSequence).delete(i4 - (charSequence.length() - C1147504Uc.LIZ()), i4);
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context = roomNoticeBaseDialog.getContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("介绍文案最多");
                        sb.append(C1147504Uc.LIZ());
                        sb.append((char) 23383);
                        UIToastUtil.showTextToast$default(uIToastUtil, context, StringBuilderCache.release(sb), 0, false, false, 28, (Object) null);
                        roomNoticeBaseDialog.updateTips(C1147504Uc.LIZ());
                    } else {
                        roomNoticeBaseDialog.updateTips(charSequence.length());
                    }
                    String content = ((EditText) roomNoticeBaseDialog._$_findCachedViewById(R.id.sb7)).getText().toString();
                    Intrinsics.checkNotNullParameter(content, "content");
                    boolean z = false;
                    int i5 = 0;
                    for (int i6 = 0; i6 < content.length(); i6++) {
                        if (content.charAt(i6) == '\n') {
                            i5++;
                        }
                    }
                    if (i5 >= 5) {
                        ToastUtil.centerToast("换行不能超过5个");
                        ((Editable) charSequence).delete(i, i3 + i);
                        return;
                    }
                    roomNoticeBaseDialog.getDialogCallback();
                    Room room = roomNoticeBaseDialog.getRoom();
                    if (room != null) {
                        long id = room.getId();
                        C1744906lg c1744906lg = RoomNoticeBaseDialog.Companion;
                        Pair<Long, String> pair = new Pair<>(Long.valueOf(id), charSequence.toString());
                        c1744906lg.getClass();
                        RoomNoticeBaseDialog.savedContent = pair;
                    }
                    if (charSequence.length() > 0) {
                        z = true;
                    }
                    roomNoticeBaseDialog.updateSaveButtonStatus(z);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (bundle != null) {
            dismiss();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aa5, viewGroup, false);
    }
}
