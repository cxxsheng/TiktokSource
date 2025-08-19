package com.bytedance.android.ec.core.bullet.widgets;

import X.C16N3;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public final class ECBulletCompatDialog extends AppCompatDialog {
    public static final C16N3 Companion = new Object() { // from class: X.16N3
    };

    public ECBulletCompatDialog(Context context) {
        super(context, R.style.__res_0x7f1202f1);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.16N2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4 && keyEvent.getAction() == 1) {
                    this.a.dismiss();
                    return true;
                }
                return false;
            }
        });
    }
}
