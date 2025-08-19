package X;

import android.widget.CompoundButton;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0XFG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFG implements CompoundButton.OnCheckedChangeListener {
    public final CompoundButton.OnCheckedChangeListener a;

    public C0XFG(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.a = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String str;
        if (this.a != null) {
            if (C1261570ipE.LIZIZ() && compoundButton != null && C1261510ip8.LIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                renamedArrayMap.put("id", String.valueOf(compoundButton.getId()));
                renamedArrayMap.put("vName", compoundButton.getClass().getName());
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                renamedArrayMap.put("check", str);
                C1261570ipE.LJ(C1282220jMX.LJJIII, jCurrentTimeMillis, this.a.getClass().getName(), renamedArrayMap);
            }
            this.a.onCheckedChanged(compoundButton, z);
        }
    }
}
