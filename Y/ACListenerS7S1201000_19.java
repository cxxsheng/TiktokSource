package Y;

import X.C0W66;
import X.C0W6I;
import android.view.View;
import com.ss.android.ugc.aweme.setting.ui.SettingControlItemDialog;

/* loaded from: classes13.dex */
public class ACListenerS7S1201000_19 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS7S1201000_19 aCListenerS7S1201000_19, View view) {
        SettingControlItemDialog settingControlItemDialog = (SettingControlItemDialog) aCListenerS7S1201000_19.l1;
        C0W6I c0w6i = (C0W6I) aCListenerS7S1201000_19.l2;
        int i = aCListenerS7S1201000_19.i3;
        String str = aCListenerS7S1201000_19.s0;
        settingControlItemDialog.setChecked(view);
        c0w6i.sendRequest("favorite_on_item_permission", 0);
        C0W66.LIZ(i, c0w6i.a, str);
        settingControlItemDialog.dismiss();
    }

    public static final void onClick$1(ACListenerS7S1201000_19 aCListenerS7S1201000_19, View view) {
        SettingControlItemDialog settingControlItemDialog = (SettingControlItemDialog) aCListenerS7S1201000_19.l1;
        C0W6I c0w6i = (C0W6I) aCListenerS7S1201000_19.l2;
        int i = aCListenerS7S1201000_19.i3;
        String str = aCListenerS7S1201000_19.s0;
        settingControlItemDialog.setChecked(view);
        c0w6i.sendRequest("favorite_on_item_permission", 2);
        C0W66.LIZ(i, c0w6i.a, str);
        settingControlItemDialog.dismiss();
    }

    public ACListenerS7S1201000_19(SettingControlItemDialog settingControlItemDialog, C0W6I c0w6i, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = settingControlItemDialog;
        this.l2 = c0w6i;
        this.i3 = i;
        this.s0 = str;
    }
}
