package androidx.fragment.app;

import X.AbstractC2280941E9p;
import X.C1E8O;
import X.C1E92;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.util.Preconditions;
import androidx.lifecycle.ViewModelStoreOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class FragmentController {
    public final C1E92<?> mHost;

    public void dispatchReallyStop() {
    }

    public void doLoaderDestroy() {
    }

    public void doLoaderRetain() {
    }

    public void doLoaderStart() {
    }

    public void doLoaderStop(boolean z) {
    }

    public void dumpLoaders(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void reportLoaderStart() {
    }

    public void restoreLoaderNonConfig(RenamedSimpleArrayMap<String, AbstractC2280941E9p> renamedSimpleArrayMap) {
    }

    public RenamedSimpleArrayMap<String, AbstractC2280941E9p> retainLoaderNonConfig() {
        return null;
    }

    public void dispatchActivityCreated() {
        this.mHost.d.dispatchActivityCreated();
    }

    public void dispatchCreate() {
        this.mHost.d.dispatchCreate();
    }

    public void dispatchDestroy() {
        this.mHost.d.dispatchDestroy();
    }

    public void dispatchDestroyView() {
        this.mHost.d.dispatchDestroyView();
    }

    public void dispatchLowMemory() {
        this.mHost.d.dispatchLowMemory();
    }

    public void dispatchPause() {
        this.mHost.d.dispatchPause();
    }

    public void dispatchResume() {
        this.mHost.d.dispatchResume();
    }

    public void dispatchStart() {
        this.mHost.d.dispatchStart();
    }

    public void dispatchStop() {
        this.mHost.d.dispatchStop();
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mHost.d;
    }

    public AbstractC2280941E9p getSupportLoaderManager() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    public void noteStateNotSaved() {
        this.mHost.d.noteStateNotSaved();
    }

    public boolean execPendingActions() {
        return this.mHost.d.execPendingActions(true);
    }

    public int getActiveFragmentsCount() {
        return this.mHost.d.getActiveFragmentCount();
    }

    public C1E8O retainNestedNonConfig() {
        return this.mHost.d.retainNonConfig();
    }

    public Parcelable saveAllState() {
        return this.mHost.d.saveAllState();
    }

    public List<Fragment> retainNonConfig() {
        C1E8O c1e8oRetainNonConfig = this.mHost.d.retainNonConfig();
        if (c1e8oRetainNonConfig != null && c1e8oRetainNonConfig.LIZ != null) {
            return new ArrayList(c1e8oRetainNonConfig.LIZ);
        }
        return null;
    }

    public FragmentController(C1E92<?> c1e92) {
        this.mHost = c1e92;
    }

    public void attachHost(Fragment fragment) {
        C1E92<?> c1e92 = this.mHost;
        c1e92.d.attachController(c1e92, c1e92, fragment);
    }

    public void dispatchConfigurationChanged(Configuration configuration) {
        this.mHost.d.dispatchConfigurationChanged(configuration);
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
        this.mHost.d.dispatchMultiWindowModeChanged(z);
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        this.mHost.d.dispatchOptionsMenuClosed(menu);
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
        this.mHost.d.dispatchPictureInPictureModeChanged(z);
    }

    public static FragmentController createController(C1E92<?> c1e92) {
        Preconditions.checkNotNull(c1e92, "callbacks == null");
        return new FragmentController(c1e92);
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        return this.mHost.d.dispatchContextItemSelected(menuItem);
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        return this.mHost.d.dispatchOptionsItemSelected(menuItem);
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        return this.mHost.d.dispatchPrepareOptionsMenu(menu);
    }

    public Fragment findFragmentByWho(String str) {
        return this.mHost.d.findFragmentByWho(str);
    }

    public List<Fragment> getActiveFragments(List<Fragment> list) {
        return this.mHost.d.getActiveFragments();
    }

    public void restoreSaveState(Parcelable parcelable) {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 instanceof ViewModelStoreOwner) {
            c1e92.d.restoreSaveState(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    public void restoreAllState(Parcelable parcelable, C1E8O c1e8o) {
        this.mHost.d.restoreAllState(parcelable, c1e8o);
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        return this.mHost.d.dispatchCreateOptionsMenu(menu, menuInflater);
    }

    public void restoreAllState(Parcelable parcelable, List<Fragment> list) {
        this.mHost.d.restoreAllState(parcelable, new C1E8O(list, null, null));
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mHost.d.getLayoutInflaterFactory().onCreateView(view, str, context, attributeSet);
    }
}
