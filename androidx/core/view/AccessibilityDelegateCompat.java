package androidx.core.view;

import X.C19862212gj;
import X.C1CWG;
import X.C2235761CVv;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.util.Collections;
import java.util.List;

/* loaded from: classes43.dex */
public class AccessibilityDelegateCompat {
    public static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate mBridge;
    public final View.AccessibilityDelegate mOriginalDelegate;

    public View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public AccessibilityDelegateCompat() {
        this(DEFAULT_DELEGATE);
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate accessibilityDelegate) {
        this.mOriginalDelegate = accessibilityDelegate;
        this.mBridge = new C2235761CVv(this);
    }

    public static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> getActionList(View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> list = (List) view.getTag(R.id.zw3);
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public C1CWG getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderLIZ = C19862212gj.LIZ(this.mOriginalDelegate, view);
        if (accessibilityNodeProviderLIZ != null) {
            return new C1CWG(accessibilityNodeProviderLIZ);
        }
        return null;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public void sendAccessibilityEvent(View view, int i) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, i);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
    }

    private boolean isSpanStillValid(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpans = AccessibilityNodeInfoCompat.getClickableSpans(view.createAccessibilityNodeInfo().getText());
            if (clickableSpans != null) {
                for (ClickableSpan clickableSpan2 : clickableSpans) {
                    if (clickableSpan.equals(clickableSpan2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean performClickableSpanAction(int i, View view) {
        Reference reference;
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.zw4);
        if (sparseArray != null && (reference = (Reference) sparseArray.get(i)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) reference.get();
            if (isSpanStillValid(clickableSpan, view)) {
                clickableSpan.onClick(view);
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r6 != com.ss.android.ugc.aweme.R.id.qs) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r7 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return performClickableSpanAction(r7.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r1 = X.C19862212gj.LIZIZ(r4.mOriginalDelegate, r5, r6, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean performAccessibilityAction(android.view.View r5, int r6, android.os.Bundle r7) {
        /*
            r4 = this;
            java.util.List r3 = getActionList(r5)
            r2 = 0
        L5:
            int r0 = r3.size()
            if (r2 >= r0) goto L1d
            java.lang.Object r1 = r3.get(r2)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat) r1
            int r0 = r1.getId()
            if (r0 != r6) goto L38
            boolean r1 = r1.perform(r5, r7)
            if (r1 != 0) goto L37
        L1d:
            android.view.View$AccessibilityDelegate r0 = r4.mOriginalDelegate
            boolean r1 = X.C19862212gj.LIZIZ(r0, r5, r6, r7)
            if (r1 != 0) goto L37
            r0 = 2131362569(0x7f0a0309, float:1.8344922E38)
            if (r6 != r0) goto L37
            if (r7 == 0) goto L37
            java.lang.String r1 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r0 = -1
            int r0 = r7.getInt(r1, r0)
            boolean r1 = r4.performClickableSpanAction(r0, r5)
        L37:
            return r1
        L38:
            int r2 = r2 + 1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.AccessibilityDelegateCompat.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
    }
}
