package X;

import java.util.ArrayList;

/* renamed from: X.1Dz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277911Dz8 {
    public boolean LIZIZ;
    public final ArrayList<String> LJII;
    public String LIZ = "";
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;

    public final void LIZ() {
        if (!this.LIZIZ && this.LIZLLL > 0) {
            this.LIZJ = System.currentTimeMillis() - this.LIZLLL;
        }
    }

    public C2277911Dz8() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("format_live_tech_enter_room");
        arrayList.add("format_live_tech_enter_room_success");
        arrayList.add("format_live_tech_enter_room_fail");
        arrayList.add("format_live_tech_enter_room_cancel");
        this.LJII = arrayList;
    }
}
