package X;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.transfer.BounceBackViewPager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HE3, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HE3 implements DialogInterface.OnShowListener, DialogInterface.OnKeyListener, C1HEH {
    public AlertDialog a;
    public C1HE2 b;
    public C1025700cgn c;
    public boolean d;

    public C1HE3(Context context) {
        C1HE2 c1he2 = new C1HE2(context);
        this.b = c1he2;
        c1he2.setOnLayoutResetListener(this);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme.Translucent.NoTitleBar);
        builder.setView(this.b);
        AlertDialog alertDialogCreate = builder.create();
        this.a = alertDialogCreate;
        alertDialogCreate.setOnShowListener(this);
        this.a.setOnKeyListener(this);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        C1HE2 c1he2 = this.b;
        C1HE1 c1he1 = new C1HE1(c1he2, c1he2.d.LJII.size(), c1he2.d.LIZ);
        c1he2.c = c1he1;
        c1he1.b = c1he2.f4966m;
        BounceBackViewPager bounceBackViewPager = new BounceBackViewPager(c1he2.h);
        c1he2.b = bounceBackViewPager;
        bounceBackViewPager.setOverScrollMode(2);
        c1he2.setBackgroundColor(c1he2.LIZJ(255.0f));
        c1he2.b.setVisibility(4);
        c1he2.b.setOffscreenPageLimit(c1he2.i + 1);
        c1he2.b.setAdapter(c1he2.c);
        c1he2.b.setCurrentItem(c1he2.d.LIZ);
        c1he2.addView(c1he2.b, new FrameLayout.LayoutParams(-1, -1));
        int i = c1he2.d.LIZ;
        if (i < 0) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("service", "preview");
            eventJsonBuilderNewBuilder.addValuePair("status", c1he2.d.LJIILIIL);
            C1271630j5S.monitorCommonLog("poi_log", "", eventJsonBuilderNewBuilder.build());
            i = 0;
        }
        C2358521HDz c2358521HDz = new C2358521HDz(c1he2);
        C1025700cgn transConfig = c1he2.getTransConfig();
        List arrayList = transConfig.LJI;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C2358511HDy c2358511HDyLIZ = c2358521HDz.LIZ((ImageView) arrayList.get(i));
        c2358521HDz.LIZJ(transConfig.LJIIIIZZ.get(i), c2358511HDyLIZ, true);
        c1he2.addView(c2358511HDyLIZ, 1);
        c1he2.a = c2358511HDyLIZ;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1 && !keyEvent.isCanceled() && this.d && this.b.LIZIZ(this.c.LIZ)) {
            this.d = false;
        }
        return true;
    }
}
