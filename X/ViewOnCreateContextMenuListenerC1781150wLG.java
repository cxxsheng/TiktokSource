package X;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class ViewOnCreateContextMenuListenerC1781150wLG extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
    public MenuItem.OnMenuItemClickListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnCreateContextMenuListenerC1781150wLG(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void h2(ContextMenu contextMenu, int i, String menuItemTitle) {
        Intrinsics.checkNotNullParameter(contextMenu, "contextMenu");
        Intrinsics.checkNotNullParameter(menuItemTitle, "menuItemTitle");
        contextMenu.add(0, i, 0, menuItemTitle).setOnMenuItemClickListener(this.a);
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu != null) {
            h2(contextMenu, 100, "info");
            h2(contextMenu, 102, "copy path");
            h2(contextMenu, 104, "save to");
            h2(contextMenu, 101, "delete");
        }
    }
}
