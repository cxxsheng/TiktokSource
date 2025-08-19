package X;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0hcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ActionModeCallbackC1215510hcw implements ActionMode.Callback {
    public final TextView a;
    public final Function1<String, Unit> b;
    public final Function1<String, Unit> c;
    public ActionMode d;

    public final String LIZ() {
        int length = this.a.length();
        int i = 0;
        if (this.a.isFocused()) {
            int selectionStart = this.a.getSelectionStart();
            int selectionEnd = this.a.getSelectionEnd();
            int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
            length = Math.max(0, Math.max(selectionStart, selectionEnd));
            i = iMax;
        }
        CharSequence text = this.a.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text.subSequence(i, length).toString();
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.d = null;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        Integer numValueOf;
        if (menuItem != null && (numValueOf = Integer.valueOf(menuItem.getItemId())) != null && numValueOf.intValue() == R.id._295_res_0x7f0abdbd) {
            this.b.invoke(LIZ());
            if (actionMode != null) {
                actionMode.finish();
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        if (menu != null) {
            int groupId = 0;
            int order = 0;
            for (int size = menu.size() - 1; -1 < size; size--) {
                MenuItem item = menu.getItem(size);
                if (item.getItemId() == 16908321) {
                    groupId = item.getGroupId();
                    order = item.getOrder();
                }
            }
            menu.add(groupId, R.id._295_res_0x7f0abdbd, order + 1, "搜索");
        }
        this.d = actionMode;
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        if (menu != null) {
            for (int size = menu.size() - 1; -1 < size; size--) {
                try {
                    MenuItem item = menu.getItem(size);
                    CharSequence title = item.getTitle();
                    Intrinsics.checkNotNull(title);
                    if (StringsKt__StringsKt.contains$default(title, (CharSequence) "搜索", false, 2, (Object) null) && item.getItemId() != R.id._295_res_0x7f0abdbd) {
                        menu.removeItem(item.getItemId());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sel5.sea325", "opre2actmod1", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        }
        this.c.invoke(LIZ());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionModeCallbackC1215510hcw(TextView tv, Function1<? super String, Unit> searchClickCallback, Function1<? super String, Unit> searchShowCallback) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(searchClickCallback, "searchClickCallback");
        Intrinsics.checkNotNullParameter(searchShowCallback, "searchShowCallback");
        this.a = tv;
        this.b = searchClickCallback;
        this.c = searchShowCallback;
    }
}
