package X;

import android.widget.CompoundButton;

/* renamed from: X.0W6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822100W6r extends C822130W6u<CompoundButton.OnCheckedChangeListener> implements CompoundButton.OnCheckedChangeListener {
    public C822100W6r(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super(onCheckedChangeListener);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = (CompoundButton.OnCheckedChangeListener) this.a;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }
}
