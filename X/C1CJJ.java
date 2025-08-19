package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1CJJ, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJJ implements C1CJW {
    public static final int[] sCategoryToOrder = {1, 4, 5, 3, 2, 0};
    public C1CJP mCallback;
    public final Context mContext;
    public ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    public int mDefaultShowAsAction;
    public C1CJK mExpandedItem;
    public Drawable mHeaderIcon;
    public CharSequence mHeaderTitle;
    public View mHeaderView;
    public boolean mIsClosing;
    public boolean mItemsChangedWhileDispatchPrevented;
    public boolean mOptionalIconsVisible;
    public boolean mOverrideVisibleItems;
    public boolean mPreventDispatchingItemsChanged;
    public boolean mQwertyMode;
    public final Resources mResources;
    public boolean mShortcutsVisible;
    public boolean mStructureChangedWhileDispatchPrevented;
    public ArrayList<C1CJK> mTempShortcutItemList = new ArrayList<>();
    public CopyOnWriteArrayList<WeakReference<C1CJN>> mPresenters = new CopyOnWriteArrayList<>();
    public boolean mGroupDividerEnabled = false;
    public ArrayList<C1CJK> mItems = new ArrayList<>();
    public ArrayList<C1CJK> mVisibleItems = new ArrayList<>();
    public boolean mIsVisibleItemsStale = true;
    public ArrayList<C1CJK> mActionItems = new ArrayList<>();
    public ArrayList<C1CJK> mNonActionItems = new ArrayList<>();
    public boolean mIsActionItemsStale = true;

    /* renamed from: androidx_appcompat_view_menu_MenuBuilder_-505151683_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m26xfa1e3b7(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-505151683);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* renamed from: androidx_appcompat_view_menu_MenuBuilder_-505151683_android_content_pm_PackageManager_queryIntentActivityOptions, reason: not valid java name */
    public static List m27xe807854a(PackageManager packageManager, ComponentName componentName, Intent[] intentArr, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101315, packageManager)) {
            return packageManager.queryIntentActivityOptions(componentName, intentArr, intent, i);
        }
        Object[] objArr = {componentName, intentArr, intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101315, packageManager, objArr)) {
            return packageManager.queryIntentActivityOptions(componentName, intentArr, intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-505151683);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101315, "android/content/pm/PackageManager", "queryIntentActivityOptions", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivityOptions(componentName, intentArr, intent, i);
    }

    public String getActionViewStatesKey() {
        return "android:menu:actionviewstates";
    }

    public C1CJJ getRootMenu() {
        return this;
    }

    public Context getContext() {
        return this.mContext;
    }

    public C1CJK getExpandedItem() {
        return this.mExpandedItem;
    }

    public Drawable getHeaderIcon() {
        return this.mHeaderIcon;
    }

    public CharSequence getHeaderTitle() {
        return this.mHeaderTitle;
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    public boolean getOptionalIconsVisible() {
        return this.mOptionalIconsVisible;
    }

    public Resources getResources() {
        return this.mResources;
    }

    public boolean isGroupDividerEnabled() {
        return this.mGroupDividerEnabled;
    }

    public boolean isQwertyMode() {
        return this.mQwertyMode;
    }

    public boolean isShortcutsVisible() {
        return this.mShortcutsVisible;
    }

    public void changeMenuMode() {
        C1CJP c1cjp = this.mCallback;
        if (c1cjp != null) {
            c1cjp.onMenuModeChange(this);
        }
    }

    @Override // android.view.Menu
    public void close() {
        close(true);
    }

    public ArrayList<C1CJK> getActionItems() {
        flagActionItems();
        return this.mActionItems;
    }

    public ArrayList<C1CJK> getNonActionItems() {
        flagActionItems();
        return this.mNonActionItems;
    }

    @Override // android.view.Menu
    public int size() {
        return this.mItems.size();
    }

    public void clearHeader() {
        this.mHeaderIcon = null;
        this.mHeaderTitle = null;
        this.mHeaderView = null;
        onItemsChanged(false);
    }

    public void startDispatchingItemsChanged() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented) {
            this.mItemsChangedWhileDispatchPrevented = false;
            onItemsChanged(this.mStructureChangedWhileDispatchPrevented);
        }
    }

    public void stopDispatchingItemsChanged() {
        if (!this.mPreventDispatchingItemsChanged) {
            this.mPreventDispatchingItemsChanged = true;
            this.mItemsChangedWhileDispatchPrevented = false;
            this.mStructureChangedWhileDispatchPrevented = false;
        }
    }

    @Override // android.view.Menu
    public void clear() {
        C1CJK c1cjk = this.mExpandedItem;
        if (c1cjk != null) {
            collapseItemActionView(c1cjk);
        }
        this.mItems.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.mPreventDispatchingItemsChanged = true;
        clear();
        clearHeader();
        this.mPresenters.clear();
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        onItemsChanged(true);
    }

    public ArrayList<C1CJK> getVisibleItems() {
        if (!this.mIsVisibleItemsStale) {
            return this.mVisibleItems;
        }
        this.mVisibleItems.clear();
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            C1CJK c1cjk = this.mItems.get(i);
            if (c1cjk.isVisible()) {
                this.mVisibleItems.add(c1cjk);
            }
        }
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.mOverrideVisibleItems) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.mItems.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void flagActionItems() {
        ArrayList<C1CJK> visibleItems = getVisibleItems();
        if (!this.mIsActionItemsStale) {
            return;
        }
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        boolean zFlagActionItems = false;
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn = next.get();
            if (c1cjn == null) {
                this.mPresenters.remove(next);
            } else {
                zFlagActionItems |= c1cjn.flagActionItems();
            }
        }
        if (zFlagActionItems) {
            this.mActionItems.clear();
            this.mNonActionItems.clear();
            int size = visibleItems.size();
            for (int i = 0; i < size; i++) {
                C1CJK c1cjk = visibleItems.get(i);
                if ((c1cjk.LJJ & 32) == 32) {
                    this.mActionItems.add(c1cjk);
                } else {
                    this.mNonActionItems.add(c1cjk);
                }
            }
        } else {
            this.mActionItems.clear();
            this.mNonActionItems.clear();
            this.mNonActionItems.addAll(getVisibleItems());
        }
        this.mIsActionItemsStale = false;
    }

    public void restorePresenterStates(Bundle bundle) {
        dispatchRestoreInstanceState(bundle);
    }

    public void savePresenterStates(Bundle bundle) {
        dispatchSaveInstanceState(bundle);
    }

    public void setCallback(C1CJP c1cjp) {
        this.mCallback = c1cjp;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mCurrentMenuInfo = contextMenuInfo;
    }

    public C1CJJ setDefaultShowAsAction(int i) {
        this.mDefaultShowAsAction = i;
        return this;
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.mGroupDividerEnabled = z;
    }

    public void setOptionalIconsVisible(boolean z) {
        this.mOptionalIconsVisible = z;
    }

    public void setOverrideVisibleItems(boolean z) {
        this.mOverrideVisibleItems = z;
    }

    public void addMenuPresenter(C1CJN c1cjn) {
        addMenuPresenter(c1cjn, this.mContext);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public int findGroupIndex(int i) {
        return findGroupIndex(i, 0);
    }

    public void onItemActionRequestChanged(C1CJK c1cjk) {
        this.mIsActionItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemVisibleChanged(C1CJK c1cjk) {
        this.mIsVisibleItemsStale = true;
        onItemsChanged(true);
    }

    public void removeItemAt(int i) {
        removeItemAtInt(i, true);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.mQwertyMode = z;
        onItemsChanged(false);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return addInternal(0, 0, 0, this.mResources.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.mResources.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.mItems.get(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        removeItemAtInt(findItemIndex(i), true);
    }

    public C1CJJ setHeaderIconInt(int i) {
        setHeaderInternal(0, null, i, null, null);
        return this;
    }

    public C1CJJ setHeaderTitleInt(CharSequence charSequence) {
        setHeaderInternal(0, charSequence, 0, null, null);
        return this;
    }

    public C1CJJ setHeaderViewInt(View view) {
        setHeaderInternal(0, null, 0, null, view);
        return this;
    }

    public void setShortcutsVisible(boolean z) {
        if (this.mShortcutsVisible == z) {
            return;
        }
        setShortcutsVisibleInner(z);
        onItemsChanged(false);
    }

    public static int getOrdering(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = sCategoryToOrder;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setShortcutsVisibleInner(boolean r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L1e
            android.content.res.Resources r0 = r3.mResources
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.keyboard
            r2 = 1
            if (r0 == r2) goto L1e
            android.content.Context r0 = r3.mContext
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r0)
            android.content.Context r0 = r3.mContext
            boolean r0 = androidx.core.view.ViewConfigurationCompat.shouldShowMenuShortcutsWhenKeyboardPresent(r1, r0)
            if (r0 == 0) goto L1e
        L1b:
            r3.mShortcutsVisible = r2
            return
        L1e:
            r2 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CJJ.setShortcutsVisibleInner(boolean):void");
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return addInternal(0, 0, 0, charSequence);
    }

    public int findItemIndex(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.mItems.get(i2).LIZ == i) {
                return i2;
            }
        }
        return -1;
    }

    public void onItemsChanged(boolean z) {
        if (!this.mPreventDispatchingItemsChanged) {
            if (z) {
                this.mIsVisibleItemsStale = true;
                this.mIsActionItemsStale = true;
            }
            dispatchPresenterUpdate(z);
            return;
        }
        this.mItemsChangedWhileDispatchPrevented = true;
        if (!z) {
            return;
        }
        this.mStructureChangedWhileDispatchPrevented = true;
    }

    public C1CJJ setHeaderIconInt(Drawable drawable) {
        setHeaderInternal(0, null, 0, drawable, null);
        return this;
    }

    public C1CJJ setHeaderTitleInt(int i) {
        setHeaderInternal(i, null, 0, null, null);
        return this;
    }

    private void dispatchPresenterUpdate(boolean z) {
        if (this.mPresenters.isEmpty()) {
            return;
        }
        stopDispatchingItemsChanged();
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn = next.get();
            if (c1cjn == null) {
                this.mPresenters.remove(next);
            } else {
                c1cjn.updateMenuView(z);
            }
        }
        startDispatchingItemsChanged();
    }

    public final void close(boolean z) {
        if (this.mIsClosing) {
            return;
        }
        this.mIsClosing = true;
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn = next.get();
            if (c1cjn == null) {
                this.mPresenters.remove(next);
            } else {
                c1cjn.onCloseMenu(this, z);
            }
        }
        this.mIsClosing = false;
    }

    public boolean collapseItemActionView(C1CJK c1cjk) {
        boolean zCollapseItemActionView = false;
        if (!this.mPresenters.isEmpty() && this.mExpandedItem == c1cjk) {
            stopDispatchingItemsChanged();
            Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference<C1CJN> next = it.next();
                C1CJN c1cjn = next.get();
                if (c1cjn == null) {
                    this.mPresenters.remove(next);
                } else {
                    zCollapseItemActionView = c1cjn.collapseItemActionView(this, c1cjk);
                    if (zCollapseItemActionView) {
                        break;
                    }
                }
            }
            startDispatchingItemsChanged();
            if (zCollapseItemActionView) {
                this.mExpandedItem = null;
            }
        }
        return zCollapseItemActionView;
    }

    public boolean expandItemActionView(C1CJK c1cjk) {
        boolean zExpandItemActionView = false;
        if (this.mPresenters.isEmpty()) {
            return false;
        }
        stopDispatchingItemsChanged();
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn = next.get();
            if (c1cjn == null) {
                this.mPresenters.remove(next);
            } else {
                zExpandItemActionView = c1cjn.expandItemActionView(this, c1cjk);
                if (zExpandItemActionView) {
                    break;
                }
            }
        }
        startDispatchingItemsChanged();
        if (zExpandItemActionView) {
            this.mExpandedItem = c1cjk;
        }
        return zExpandItemActionView;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            C1CJK c1cjk = this.mItems.get(i2);
            if (c1cjk.LIZ == i) {
                return c1cjk;
            }
            if (c1cjk.hasSubMenu() && (menuItemFindItem = c1cjk.LJIILJJIL.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iFindGroupIndex = findGroupIndex(i);
        if (iFindGroupIndex >= 0) {
            int size = this.mItems.size() - iFindGroupIndex;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.mItems.get(iFindGroupIndex).LIZIZ != i) {
                    break;
                }
                removeItemAtInt(iFindGroupIndex, false);
                i2 = i3;
            }
            onItemsChanged(true);
        }
    }

    public void removeMenuPresenter(C1CJN c1cjn) {
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn2 = next.get();
            if (c1cjn2 == null || c1cjn2 == c1cjn) {
                this.mPresenters.remove(next);
            }
        }
    }

    public C1CJJ(Context context) {
        this.mContext = context;
        this.mResources = context.getResources();
        setShortcutsVisibleInner(true);
    }

    private void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !this.mPresenters.isEmpty()) {
            Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference<C1CJN> next = it.next();
                C1CJN c1cjn = next.get();
                if (c1cjn == null) {
                    this.mPresenters.remove(next);
                } else {
                    int id = c1cjn.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        c1cjn.onRestoreInstanceState(parcelable);
                    }
                }
            }
        }
    }

    private void dispatchSaveInstanceState(Bundle bundle) {
        Parcelable parcelableOnSaveInstanceState;
        if (this.mPresenters.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn = next.get();
            if (c1cjn == null) {
                this.mPresenters.remove(next);
            } else {
                int id = c1cjn.getId();
                if (id > 0 && (parcelableOnSaveInstanceState = c1cjn.onSaveInstanceState()) != null) {
                    sparseArray.put(id, parcelableOnSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public void restoreActionViewStates(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(getActionViewStatesKey());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((C1CJJ) item.getSubMenu()).restoreActionViewStates(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 > 0 && (menuItemFindItem = findItem(i2)) != null) {
            menuItemFindItem.expandActionView();
        }
    }

    public void saveActionViewStates(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((C1CJJ) item.getSubMenu()).saveActionViewStates(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(getActionViewStatesKey(), sparseArray);
        }
    }

    public void setExclusiveItemChecked(MenuItem menuItem) {
        int i;
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        stopDispatchingItemsChanged();
        for (int i2 = 0; i2 < size; i2++) {
            C1CJK c1cjk = this.mItems.get(i2);
            if (c1cjk.LIZIZ == groupId) {
                boolean z = true;
                if ((c1cjk.LJJ & 4) != 0 && c1cjk.isCheckable()) {
                    if (c1cjk != menuItem) {
                        z = false;
                    }
                    int i3 = c1cjk.LJJ;
                    int i4 = i3 & (-3);
                    if (z) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    int i5 = i | i4;
                    c1cjk.LJJ = i5;
                    if (i3 != i5) {
                        c1cjk.LJIILIIL.onItemsChanged(false);
                    }
                }
            }
        }
        startDispatchingItemsChanged();
    }

    public boolean performItemAction(MenuItem menuItem, int i) {
        return performItemAction(menuItem, null, i);
    }

    public boolean dispatchMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
        C1CJP c1cjp = this.mCallback;
        if (c1cjp != null && c1cjp.onMenuItemSelected(c1cjj, menuItem)) {
            return true;
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        if (findItemWithShortcutForKey(i, keyEvent) != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return performItemAction(findItem(i), i2);
    }

    public static int findInsertIndex(ArrayList<C1CJK> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).LIZLLL <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    private void removeItemAtInt(int i, boolean z) {
        if (i >= 0 && i < this.mItems.size()) {
            this.mItems.remove(i);
            if (z) {
                onItemsChanged(true);
            }
        }
    }

    public void addMenuPresenter(C1CJN c1cjn, Context context) {
        this.mPresenters.add(new WeakReference<>(c1cjn));
        c1cjn.initForMenu(context, this);
        this.mIsActionItemsStale = true;
    }

    public int findGroupIndex(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.mItems.get(i2).LIZIZ == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1CJK c1cjk = this.mItems.get(i2);
            if (c1cjk.LIZIZ == i) {
                c1cjk.setEnabled(z);
            }
        }
    }

    private boolean dispatchSubMenuSelected(C1CJL c1cjl, C1CJN c1cjn) {
        boolean zOnSubMenuSelected = false;
        if (this.mPresenters.isEmpty()) {
            return false;
        }
        if (c1cjn != null) {
            zOnSubMenuSelected = c1cjn.onSubMenuSelected(c1cjl);
        }
        Iterator<WeakReference<C1CJN>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<C1CJN> next = it.next();
            C1CJN c1cjn2 = next.get();
            if (c1cjn2 == null) {
                this.mPresenters.remove(next);
            } else if (!zOnSubMenuSelected) {
                zOnSubMenuSelected = c1cjn2.onSubMenuSelected(c1cjl);
            }
        }
        return zOnSubMenuSelected;
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int i2;
        int size = this.mItems.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            C1CJK c1cjk = this.mItems.get(i3);
            if (c1cjk.LIZIZ == i) {
                int i4 = c1cjk.LJJ;
                int i5 = i4 & (-9);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                int i6 = i5 | i2;
                c1cjk.LJJ = i6;
                if (i4 != i6) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            onItemsChanged(true);
        }
    }

    public C1CJK findItemWithShortcutForKey(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<C1CJK> arrayList = this.mTempShortcutItemList;
        arrayList.clear();
        findItemsWithShortcutForKey(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zIsQwertyMode = isQwertyMode();
        for (int i2 = 0; i2 < size; i2++) {
            C1CJK c1cjk = arrayList.get(i2);
            if (zIsQwertyMode) {
                c = c1cjk.LJIIIZ;
            } else {
                c = c1cjk.LJII;
            }
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zIsQwertyMode && c == '\b' && i == 67))) {
                return c1cjk;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        boolean zPerformItemAction;
        C1CJK c1cjkFindItemWithShortcutForKey = findItemWithShortcutForKey(i, keyEvent);
        if (c1cjkFindItemWithShortcutForKey != null) {
            zPerformItemAction = performItemAction(c1cjkFindItemWithShortcutForKey, i2);
        } else {
            zPerformItemAction = false;
        }
        if ((i2 & 2) != 0) {
            close(true);
        }
        return zPerformItemAction;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1CJK c1cjk = this.mItems.get(i2);
            if (c1cjk.LIZIZ == i) {
                c1cjk.LJFF(z2);
                c1cjk.setCheckable(z);
            }
        }
    }

    public void findItemsWithShortcutForKey(List<C1CJK> list, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean zIsQwertyMode = isQwertyMode();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (!keyEvent.getKeyData(keyData) && i != 67) {
            return;
        }
        int size = this.mItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1CJK c1cjk = this.mItems.get(i3);
            if (c1cjk.hasSubMenu()) {
                c1cjk.LJIILJJIL.findItemsWithShortcutForKey(list, i, keyEvent);
            }
            if (zIsQwertyMode) {
                c = c1cjk.LJIIIZ;
                i2 = c1cjk.LJIIJ;
            } else {
                c = c1cjk.LJII;
                i2 = c1cjk.LJIIIIZZ;
            }
            if ((modifiers & 69647) == (i2 & 69647) && c != 0) {
                char[] cArr = keyData.meta;
                if ((c == cArr[0] || c == cArr[2] || (zIsQwertyMode && c == '\b' && i == 67)) && c1cjk.isEnabled()) {
                    list.add(c1cjk);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean performItemAction(android.view.MenuItem r8, X.C1CJN r9, int r10) {
        /*
            r7 = this;
            X.1CJK r8 = (X.C1CJK) r8
            r3 = 0
            if (r8 == 0) goto L9a
            boolean r0 = r8.isEnabled()
            if (r0 == 0) goto L9a
            android.view.MenuItem$OnMenuItemClickListener r0 = r8.LJIILL
            r2 = 1
            if (r0 == 0) goto L74
            boolean r0 = r0.onMenuItemClick(r8)
            if (r0 == 0) goto L74
        L16:
            r6 = 1
        L17:
            X.1CJO r5 = r8.LJJII
            if (r5 == 0) goto L72
            boolean r0 = r5.LIZ()
            if (r0 == 0) goto L72
            r4 = 1
        L22:
            boolean r0 = r8.LJ()
            if (r0 == 0) goto L33
            boolean r0 = r8.expandActionView()
            r6 = r6 | r0
            if (r6 == 0) goto L32
            r7.close(r2)
        L32:
            return r6
        L33:
            boolean r0 = r8.hasSubMenu()
            if (r0 != 0) goto L43
            if (r4 != 0) goto L43
            r0 = r10 & 1
            if (r0 != 0) goto L32
            r7.close(r2)
            return r6
        L43:
            r0 = r10 & 4
            if (r0 != 0) goto L4a
            r7.close(r3)
        L4a:
            boolean r0 = r8.hasSubMenu()
            if (r0 != 0) goto L60
            X.1CJL r1 = new X.1CJL
            android.content.Context r0 = r7.getContext()
            r1.<init>(r0, r7, r8)
            r8.LJIILJJIL = r1
            java.lang.CharSequence r0 = r8.LJ
            r1.setHeaderTitle(r0)
        L60:
            X.1CJL r0 = r8.LJIILJJIL
            if (r4 == 0) goto L67
            r5.LJFF(r0)
        L67:
            boolean r0 = r7.dispatchSubMenuSelected(r0, r9)
            r6 = r6 | r0
            if (r6 != 0) goto L32
            r7.close(r2)
            return r6
        L72:
            r4 = 0
            goto L22
        L74:
            X.1CJJ r0 = r8.LJIILIIL
            boolean r0 = r0.dispatchMenuItemSelected(r0, r8)
            if (r0 != 0) goto L16
            android.content.Intent r0 = r8.LJI
            if (r0 == 0) goto L8c
            X.1CJJ r0 = r8.LJIILIIL     // Catch: android.content.ActivityNotFoundException -> L8c
            android.content.Context r1 = r0.getContext()     // Catch: android.content.ActivityNotFoundException -> L8c
            android.content.Intent r0 = r8.LJI     // Catch: android.content.ActivityNotFoundException -> L8c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r1, r0)     // Catch: android.content.ActivityNotFoundException -> L8c
            goto L16
        L8c:
            X.1CJO r0 = r8.LJJII
            if (r0 == 0) goto L97
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L97
            goto L16
        L97:
            r6 = 0
            goto L17
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CJJ.performItemAction(android.view.MenuItem, X.1CJN, int):boolean");
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return addInternal(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.mResources.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return addInternal(i, i2, i3, this.mResources.getString(i4));
    }

    public MenuItem addInternal(int i, int i2, int i3, CharSequence charSequence) {
        int ordering = getOrdering(i3);
        C1CJK c1cjkCreateNewMenuItem = createNewMenuItem(i, i2, i3, ordering, charSequence, this.mDefaultShowAsAction);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.mCurrentMenuInfo;
        if (contextMenuInfo != null) {
            c1cjkCreateNewMenuItem.LJJIIJZLJL = contextMenuInfo;
        }
        ArrayList<C1CJK> arrayList = this.mItems;
        arrayList.add(findInsertIndex(arrayList, ordering), c1cjkCreateNewMenuItem);
        onItemsChanged(true);
        return c1cjkCreateNewMenuItem;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C1CJK c1cjk = (C1CJK) addInternal(i, i2, i3, charSequence);
        C1CJL c1cjl = new C1CJL(this.mContext, this, c1cjk);
        c1cjk.LJIILJJIL = c1cjl;
        c1cjl.setHeaderTitle(c1cjk.LJ);
        return c1cjl;
    }

    private void setHeaderInternal(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = getResources();
        if (view != null) {
            this.mHeaderView = view;
            this.mHeaderTitle = null;
            this.mHeaderIcon = null;
        } else {
            if (i > 0) {
                this.mHeaderTitle = resources.getText(i);
            } else if (charSequence != null) {
                this.mHeaderTitle = charSequence;
            }
            if (i2 > 0) {
                this.mHeaderIcon = ContextCompat.getDrawable(getContext(), i2);
            } else if (drawable != null) {
                this.mHeaderIcon = drawable;
            }
            this.mHeaderView = null;
        }
        onItemsChanged(false);
    }

    private C1CJK createNewMenuItem(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C1CJK(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int size;
        Intent intent2;
        int i5;
        PackageManager packageManager = this.mContext.getPackageManager();
        List listM27xe807854a = m27xe807854a(packageManager, componentName, intentArr, intent, 0);
        if (listM27xe807854a != null) {
            size = listM27xe807854a.size();
        } else {
            size = 0;
        }
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = (ResolveInfo) listM27xe807854a.get(i6);
            int i7 = resolveInfo.specificIndex;
            if (i7 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i7];
            }
            Intent intent3 = new Intent(intent2);
            intent3.setComponent(new ComponentName(m26xfa1e3b7(resolveInfo.activityInfo.applicationInfo), resolveInfo.activityInfo.name));
            MenuItem intent4 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent3);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent4;
            }
        }
        return size;
    }
}
