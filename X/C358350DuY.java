package X;

import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358350DuY {
    public static final /* synthetic */ int LIZJ = 0;
    public final RecyclerView LIZ;
    public final OverScroller LIZIZ;

    public final float LIZ() {
        int startY;
        int i;
        float currVelocity;
        OverScroller overScroller = this.LIZIZ;
        int finalY = 0;
        if (overScroller != null) {
            startY = overScroller.getStartY();
        } else {
            startY = 0;
        }
        OverScroller overScroller2 = this.LIZIZ;
        if (overScroller2 != null) {
            finalY = overScroller2.getFinalY();
        }
        if (startY - finalY > 0) {
            i = -1;
        } else {
            i = 1;
        }
        OverScroller overScroller3 = this.LIZIZ;
        if (overScroller3 != null) {
            currVelocity = overScroller3.getCurrVelocity();
        } else {
            currVelocity = 0.0f;
        }
        return currVelocity * i * 0.7f;
    }

    public C358350DuY(RecyclerView recyclerView) {
        OverScroller overScroller;
        this.LIZ = recyclerView;
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(recyclerView);
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                if (Intrinsics.areEqual(field.getType(), OverScroller.class)) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 instanceof OverScroller) {
                        overScroller = (OverScroller) obj2;
                    } else {
                        overScroller = null;
                    }
                    this.LIZIZ = overScroller;
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.wid.nes3.rev36", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(th.getMessage());
            sb.append(' ');
            sb.append(th.getClass().getName());
            C360400Dxr.LJIIIIZZ("RevHolder Reflect Error", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
        }
    }
}
