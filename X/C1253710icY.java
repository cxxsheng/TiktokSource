package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: X.0icY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253710icY {
    public final int LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Bundle LJI;

    public C1253710icY(Activity activity) {
        Bundle extras;
        Uri data;
        String string;
        String action;
        this.LIZ = activity.hashCode();
        this.LIZIZ = activity.getClass().getName();
        Intent intent = activity.getIntent();
        String str = "";
        this.LJ = (intent == null || (action = intent.getAction()) == null) ? "" : action;
        Intent intent2 = activity.getIntent();
        if (intent2 != null && (data = intent2.getData()) != null && (string = data.toString()) != null) {
            str = string;
        }
        this.LJFF = str;
        Intent intent3 = activity.getIntent();
        if (intent3 != null) {
            extras = intent3.getExtras();
        } else {
            extras = null;
        }
        this.LJI = extras;
    }
}
