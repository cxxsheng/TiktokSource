package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724480SNf {
    public final ArrayList<C724500SNh> LIZ;
    public final C724500SNh LIZIZ;

    public C724480SNf(ArrayList<C724500SNh> rootFunctionItemList) {
        Intrinsics.checkNotNullParameter(rootFunctionItemList, "rootFunctionItemList");
        this.LIZ = rootFunctionItemList;
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "root_item";
        c724510SNi.LIZLLL = rootFunctionItemList;
        this.LIZIZ = c724510SNi.LIZ();
    }

    public final C724500SNh LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C724500SNh c724500SNhLIZ = LIZ(type);
        if (c724500SNhLIZ == null) {
            return null;
        }
        return LIZIZ(this.LIZIZ, c724500SNhLIZ);
    }

    public final C724500SNh LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this.LIZIZ);
        while (!linkedList.isEmpty()) {
            C724500SNh c724500SNh = (C724500SNh) linkedList.poll();
            if (!TextUtils.equals(type, c724500SNh.LIZLLL)) {
                Iterator<C724500SNh> it = c724500SNh.LIZ().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C724500SNh next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    linkedList.offer(next);
                }
            } else {
                return c724500SNh;
            }
        }
        return null;
    }

    public static C724500SNh LIZIZ(C724500SNh c724500SNh, C724500SNh c724500SNh2) {
        if (c724500SNh.LIZ().contains(c724500SNh2)) {
            return c724500SNh;
        }
        Iterator<C724500SNh> it = c724500SNh.LIZ().iterator();
        while (it.hasNext()) {
            C724500SNh c724500SNhLIZIZ = LIZIZ(it.next(), c724500SNh2);
            if (c724500SNhLIZIZ != null) {
                return c724500SNhLIZIZ;
            }
        }
        return null;
    }
}
