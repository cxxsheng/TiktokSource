package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.Record;
import com.bytedance.scene.utlity.SceneInstanceUtility;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1DuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275081DuZ {
    public List<Record> LIZ = new ArrayList();

    public final List<Record> LIZJ() {
        return new ArrayList(this.LIZ);
    }

    public final Record LIZIZ() {
        if (this.LIZ.size() > 0) {
            return this.LIZ.get(r1.size() - 1);
        }
        return null;
    }

    public final void LJ(Record record) {
        ((ArrayList) this.LIZ).remove(record);
    }

    public final Record LIZLLL(Scene scene) {
        for (Record record : this.LIZ) {
            if (record.a == scene) {
                return record;
            }
        }
        return null;
    }

    public final void LJI(Bundle bundle) {
        ArrayList arrayList = new ArrayList(this.LIZ);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i <= arrayList.size() - 1; i++) {
            Record record = (Record) arrayList.get(i);
            if (record.a.isSceneRestoreEnabled()) {
                arrayList2.add(record);
            }
        }
        bundle.putParcelableArrayList("bd-scene-nav:record_stack", arrayList2);
    }

    public final void LJFF(Context context, Bundle bundle, InterfaceC709770Rm0 interfaceC709770Rm0) {
        this.LIZ = new ArrayList(bundle.getParcelableArrayList("bd-scene-nav:record_stack"));
        for (int i = 0; i < this.LIZ.size(); i++) {
            Record record = this.LIZ.get(i);
            record.a = LIZ(context, i, record, interfaceC709770Rm0);
        }
    }

    public static Scene LIZ(Context context, int i, Record record, InterfaceC709770Rm0 interfaceC709770Rm0) {
        Scene sceneLIZ;
        if (i == 0 && interfaceC709770Rm0 != null && (sceneLIZ = interfaceC709770Rm0.LIZ(context.getClassLoader(), record.i, null)) != null) {
            if (sceneLIZ.getParentScene() != null) {
                throw new IllegalArgumentException("SceneComponentFactory instantiateScene return Scene already has a parent");
            }
            return sceneLIZ;
        }
        return SceneInstanceUtility.LIZIZ(context, null, record.i);
    }
}
