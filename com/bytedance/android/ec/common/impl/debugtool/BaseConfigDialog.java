package com.bytedance.android.ec.common.impl.debugtool;

import X.C335760CzD;
import X.C357840Dtj;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public abstract class BaseConfigDialog extends AlertDialog {
    public abstract LinkedHashMap<String, Object> loadSetting();

    public void onBuildContentView(LinearLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
    }

    public abstract void onSettingUpdate(C335760CzD c335760CzD, Map<String, ? extends Object> map);

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 131080);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(4);
        }
    }

    private final View buildContentView() {
        String string;
        int i;
        Set<Map.Entry<String, Object>> setEntrySet;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        int iLIZ = C357840Dtj.LIZ(10);
        linearLayout.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        ArrayList arrayList = new ArrayList();
        final LinkedHashMap<String, Object> linkedHashMapLoadSetting = loadSetting();
        if (linkedHashMapLoadSetting != null && (setEntrySet = linkedHashMapLoadSetting.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(buildSettingItem((String) key, value));
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            final C335760CzD c335760CzD = (C335760CzD) it2.next();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            TextView textView = new TextView(getContext());
            String str = c335760CzD.LIZJ;
            if (str == null) {
                str = c335760CzD.LIZ;
            }
            textView.setText(str);
            linearLayout2.addView(textView);
            final Object obj = c335760CzD.LIZIZ;
            if (obj instanceof Boolean) {
                CheckBox checkBox = new CheckBox(getContext());
                checkBox.setChecked(((Boolean) obj).booleanValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0DPr
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        C335760CzD c335760CzD2 = c335760CzD;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        c335760CzD2.getClass();
                        Intrinsics.checkNotNullParameter(boolValueOf, "<set-?>");
                        c335760CzD2.LIZIZ = boolValueOf;
                        LinkedHashMap<String, Object> linkedHashMap = linkedHashMapLoadSetting;
                        if (linkedHashMap != null) {
                            linkedHashMap.put(c335760CzD.LIZ, Boolean.valueOf(z));
                        }
                        this.onSettingUpdate(c335760CzD, linkedHashMapLoadSetting);
                    }
                });
                linearLayout2.addView(checkBox);
            } else {
                boolean z = obj instanceof Number;
                if (z || (obj instanceof String)) {
                    final EditText editText = new EditText(getContext());
                    if (z) {
                        string = String.valueOf(((Number) obj).intValue());
                    } else {
                        string = obj.toString();
                    }
                    editText.setText(string);
                    editText.setImeOptions(6);
                    if (z) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    editText.setInputType(i);
                    editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0DPs
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView2, int i2, KeyEvent keyEvent) {
                            if (i2 == 6) {
                                if (obj instanceof Number) {
                                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(editText.getText().toString());
                                    if (intOrNull != null) {
                                        C335760CzD c335760CzD2 = c335760CzD;
                                        LinkedHashMap<String, Object> linkedHashMap = linkedHashMapLoadSetting;
                                        int iIntValue = intOrNull.intValue();
                                        String strValueOf = String.valueOf(iIntValue);
                                        c335760CzD2.getClass();
                                        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                                        c335760CzD2.LIZIZ = strValueOf;
                                        if (linkedHashMap != null) {
                                            linkedHashMap.put(c335760CzD2.LIZ, Integer.valueOf(iIntValue));
                                        }
                                    }
                                } else {
                                    String string2 = editText.getText().toString();
                                    C335760CzD c335760CzD3 = c335760CzD;
                                    LinkedHashMap<String, Object> linkedHashMap2 = linkedHashMapLoadSetting;
                                    c335760CzD3.getClass();
                                    Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                    c335760CzD3.LIZIZ = string2;
                                    if (linkedHashMap2 != null) {
                                        linkedHashMap2.put(c335760CzD3.LIZ, string2);
                                    }
                                }
                                this.onSettingUpdate(c335760CzD, linkedHashMapLoadSetting);
                                return true;
                            }
                            return false;
                        }
                    });
                    linearLayout2.addView(editText);
                }
            }
            linearLayout.addView(linearLayout2, -1, -2);
        }
        onBuildContentView(linearLayout);
        return linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseConfigDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(buildContentView());
    }

    public C335760CzD buildSettingItem(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new C335760CzD(key, value, null);
    }
}
