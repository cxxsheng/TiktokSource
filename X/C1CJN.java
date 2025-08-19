package X;

import android.content.Context;
import android.os.Parcelable;

/* renamed from: X.1CJN, reason: invalid class name */
/* loaded from: classes43.dex */
public interface C1CJN {
    boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk);

    boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk);

    boolean flagActionItems();

    int getId();

    void initForMenu(Context context, C1CJJ c1cjj);

    void onCloseMenu(C1CJJ c1cjj, boolean z);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(C1CJL c1cjl);

    void setCallback(C1CJG c1cjg);

    void updateMenuView(boolean z);
}
