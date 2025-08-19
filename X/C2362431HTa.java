package X;

import android.app.Activity;
import android.app.Application;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362431HTa {
    public static final PublishSubject<C443200HJj> LIZ;
    public static final PublishSubject<Activity> LIZIZ;
    public static final PublishSubject<Activity> LIZJ;
    public static final PublishSubject<Activity> LIZLLL;
    public static final PublishSubject<Activity> LJ;
    public static final PublishSubject<Activity> LJFF;
    public static final PublishSubject<C443200HJj> LJI;
    public static final PublishSubject<Boolean> LJII;
    public static final PublishSubject<Application> LJIIIIZZ;
    public static final PublishSubject<Boolean> LJIIIZ;
    public static volatile boolean LJIIJ;
    public static int LJIIJJI;
    public static final C2362441HTb LJIIL;
    public static WeakReference<Activity> LJIILIIL;
    public static final List<WeakReference<Activity>> LJIILJJIL;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1HTb] */
    static {
        PublishSubject<C443200HJj> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate, "PublishSubject.create<ActivityEvent>()");
        LIZ = publishSubjectCreate;
        PublishSubject<Activity> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate2, "PublishSubject.create<Activity>()");
        LIZIZ = publishSubjectCreate2;
        PublishSubject<Activity> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate3, "PublishSubject.create<Activity>()");
        LIZJ = publishSubjectCreate3;
        PublishSubject<Activity> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate4, "PublishSubject.create<Activity>()");
        LIZLLL = publishSubjectCreate4;
        PublishSubject<Activity> publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate5, "PublishSubject.create<Activity>()");
        LJ = publishSubjectCreate5;
        PublishSubject<Activity> publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate6, "PublishSubject.create<Activity>()");
        LJFF = publishSubjectCreate6;
        PublishSubject<C443200HJj> publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate7, "PublishSubject.create<ActivityEvent>()");
        LJI = publishSubjectCreate7;
        PublishSubject<Boolean> publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate8, "PublishSubject.create<Boolean>()");
        LJII = publishSubjectCreate8;
        PublishSubject<Application> publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate9, "PublishSubject.create<Application>()");
        LJIIIIZZ = publishSubjectCreate9;
        PublishSubject<Boolean> publishSubjectCreate10 = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate10, "PublishSubject.create<Boolean>()");
        LJIIIZ = publishSubjectCreate10;
        LJIIJ = true;
        LJIIL = new Object() { // from class: X.1HTb
        };
        LJIILJJIL = new ArrayList();
    }
}
