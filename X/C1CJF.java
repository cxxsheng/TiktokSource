package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.GlobalProxyLancet;

/* renamed from: X.1CJF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CJF implements C1CJN, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public C1CJJ c;
    public ExpandedMenuView d;
    public C1CJG e;
    public C1CJD f;

    @Override // X.C1CJN
    public final boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final boolean flagActionItems() {
        return false;
    }

    @Override // X.C1CJN
    public final int getId() {
        return 0;
    }

    @Override // X.C1CJN
    public final Parcelable onSaveInstanceState() {
        if (this.d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // X.C1CJN
    public final void setCallback(C1CJG c1cjg) {
        this.e = c1cjg;
    }

    @Override // X.C1CJN
    public final void updateMenuView(boolean z) {
        C1CJD c1cjd = this.f;
        if (c1cjd != null) {
            c1cjd.notifyDataSetChanged();
        }
    }

    public C1CJF(Context context) {
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    @Override // X.C1CJN
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // X.C1CJN
    public final boolean onSubMenuSelected(C1CJL c1cjl) {
        if (!c1cjl.hasVisibleItems()) {
            return false;
        }
        C1CJE c1cje = new C1CJE(c1cjl);
        AlertDialog.Builder builder = new AlertDialog.Builder(c1cjl.getContext());
        C1CJF c1cjf = new C1CJF(builder.getContext());
        c1cje.c = c1cjf;
        c1cjf.e = c1cje;
        c1cje.a.addMenuPresenter(c1cje.c);
        C1CJF c1cjf2 = c1cje.c;
        if (c1cjf2.f == null) {
            c1cjf2.f = new C1CJD(c1cjf2);
        }
        builder.setAdapter(c1cjf2.f, c1cje);
        View headerView = c1cjl.getHeaderView();
        if (headerView != null) {
            builder.setCustomTitle(headerView);
        } else {
            builder.setIcon(c1cjl.getHeaderIcon());
            builder.setTitle(c1cjl.getHeaderTitle());
        }
        builder.setOnKeyListener(c1cje);
        AlertDialog alertDialogCreate = builder.create();
        c1cje.b = alertDialogCreate;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialogCreate, c1cje);
        WindowManager.LayoutParams attributes = c1cje.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1cje.b);
        C1CJG c1cjg = this.e;
        if (c1cjg != null) {
            c1cjg.LIZ(c1cjl);
            return true;
        }
        return true;
    }

    @Override // X.C1CJN
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
        C1CJG c1cjg = this.e;
        if (c1cjg != null) {
            c1cjg.onCloseMenu(c1cjj, z);
        }
    }

    @Override // X.C1CJN
    public final void initForMenu(Context context, C1CJJ c1cjj) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = c1cjj;
        C1CJD c1cjd = this.f;
        if (c1cjd != null) {
            c1cjd.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.c.performItemAction(this.f.getItem(i), this, 0);
    }
}
