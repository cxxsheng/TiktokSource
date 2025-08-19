package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.experiment.FixDetailActLeakExperiment;
import kotlin.Lazy;

/* renamed from: X.07h8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C1971507h8 {
    public Activity a;
    public Fragment b;
    public String c;
    public int d;
    public String e;
    public String f = "click";
    public boolean g;
    public String h;

    public String LIZ() {
        return this.c;
    }

    public void onDetach() {
        this.a = null;
        Lazy lazy = FixDetailActLeakExperiment.LIZ;
        if (((Boolean) FixDetailActLeakExperiment.LIZ.getValue()).booleanValue()) {
            this.b = null;
        }
    }

    public void LIZLLL(String str) {
        this.c = str;
    }

    public void LJ(String str) {
        this.e = str;
    }

    public void LIZIZ(Activity activity, Fragment fragment) {
        this.a = activity;
        this.b = fragment;
    }

    public C1971507h8(String str, int i) {
        this.c = str;
        this.d = i;
    }
}
