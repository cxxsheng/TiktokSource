package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398880Fdj {
    public FragmentActivity LIZ;
    public Fragment LIZIZ;
    public String LIZJ;
    public InterfaceC398910Fdm<C1755170vfM> LIZLLL;
    public C1755170vfM LJ;
    public String LJFF;
    public HashMap<Object, Object> LJI;

    public final GroupChatBlockWrapper LIZ() {
        if (this.LIZ == null) {
            if (this.LIZIZ == null) {
                throw new IllegalArgumentException("both attachedActivity and attachedFragment is null");
            }
        } else if (this.LIZIZ != null) {
            throw new IllegalArgumentException("both attachedActivity and attachedFragment is no null");
        }
        return new GroupChatBlockWrapper(this);
    }

    public final void LIZJ(GroupChatBlockWrapper.FROM from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJFF = from.getValue();
    }

    public final void LIZIZ(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.LJI == null) {
            this.LJI = new HashMap<>();
        }
        HashMap<Object, Object> map = this.LJI;
        Intrinsics.checkNotNull(map);
        map.put(key, value);
    }
}
