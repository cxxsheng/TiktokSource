package X;

import android.content.Intent;
import org.json.JSONObject;

/* renamed from: X.0HXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C446850HXk {
    public final Intent LIZ;
    public final C446690HWu LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final JSONObject LJFF;
    public int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;

    public C446850HXk(Intent intent, C446690HWu c446690HWu, int i, String str, boolean z, JSONObject jSONObject) {
        String className;
        this.LJI = 1;
        this.LJIIJ = 1L;
        this.LIZ = intent;
        this.LIZIZ = c446690HWu;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = jSONObject;
        if (intent.getComponent() != null) {
            className = intent.getComponent().getClassName();
        } else {
            className = "";
        }
        this.LJII = className;
        this.LJI = intent.getIntExtra("partner_package_max_tried_times", 1);
        this.LJIIJ = intent.getIntExtra("try_delay_seconds", 1);
        this.LJIIIZ = intent.getStringExtra("backup_package");
        if (c446690HWu != null) {
            this.LJIIIIZZ = c446690HWu.LIZ;
        }
    }
}
