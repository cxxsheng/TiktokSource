package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07QD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QD {
    public final BehaviorSubject<Boolean> LIZ;
    public final BehaviorSubject<Boolean> LIZIZ;
    public final BehaviorSubject<PanelType> LIZJ;
    public final BehaviorSubject<Boolean> LIZLLL;
    public final BehaviorSubject<String> LJ;

    public C07QD() {
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZ = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LIZIZ = behaviorSubjectCreate2;
        BehaviorSubject<PanelType> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.LIZJ = behaviorSubjectCreate3;
        BehaviorSubject<Boolean> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.LIZLLL = behaviorSubjectCreate4;
        BehaviorSubject<String> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.LJ = behaviorSubjectCreate5;
    }
}
