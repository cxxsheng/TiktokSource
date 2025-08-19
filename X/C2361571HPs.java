package X;

import X.C2361571HPs;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.livesdk.chatroom.model.GameBattleInfoStickerInfo;
import com.bytedance.android.livesdk.chatroom.model.RoleInfo;
import com.bytedance.android.livesdk.gamesticker.hok.machine.BattleMachine;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361571HPs {
    public final BattleMachine LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public RoleInfo LJII;
    public C830870Wbq LJIIIIZZ;
    public C830880Wbr LJIIIZ;
    public C830850Wbo LJIIJ;
    public C2361561HPr LJIIJJI;

    public final void LIZLLL() {
        C830850Wbo c830850Wbo;
        RoleInfo roleInfo = this.LJII;
        if (roleInfo != null && (c830850Wbo = this.LJIIJ) != null) {
            this.LIZ.LIZ(new C1HQ2(roleInfo, c830850Wbo));
        }
    }

    public final void LJ() {
        C830880Wbr c830880Wbr;
        RoleInfo roleInfo = this.LJII;
        if (roleInfo != null && (c830880Wbr = this.LJIIIZ) != null) {
            this.LIZ.LIZ(new C1HQ3(roleInfo, c830880Wbr));
        }
    }

    public C2361571HPs(C2361471HPi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new BattleMachine(view);
    }

    public static C830850Wbo LIZ(C2361561HPr c2361561HPr) {
        C830850Wbo c830850WboLIZ;
        if (c2361561HPr != null && c2361561HPr.LIZ() != null && (c830850WboLIZ = c2361561HPr.LIZ()) != null && c830850WboLIZ.LIZ() > 0) {
            return c2361561HPr.LIZ();
        }
        return null;
    }

    public static C830880Wbr LIZIZ(C2361561HPr c2361561HPr) {
        C830880Wbr c830880WbrLIZIZ;
        String strLIZIZ;
        String strLIZ;
        if (c2361561HPr == null || c2361561HPr.LIZIZ() == null || (c830880WbrLIZIZ = c2361561HPr.LIZIZ()) == null || (strLIZIZ = c830880WbrLIZIZ.LIZIZ()) == null || strLIZIZ.length() == 0 || c830880WbrLIZIZ == null || (strLIZ = c830880WbrLIZIZ.LIZ()) == null || strLIZ.length() == 0) {
            return null;
        }
        return c830880WbrLIZIZ;
    }

    public final void LIZJ(GameBattleInfoStickerInfo info) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolIsLogin;
        boolean z5;
        boolean z6;
        long j;
        long j2;
        C830870Wbq c830870Wbq;
        C830870Wbq c830870Wbq2;
        Integer numLIZIZ;
        C2361561HPr c2361561HPr;
        C830870Wbq c830870Wbq3;
        long j3;
        long j4;
        C2361561HPr c2361561HPr2;
        String strLIZJ;
        String strLIZ;
        String strLIZ2;
        String strLJ;
        String strLIZLLL;
        String strLIZJ2;
        String strLJFF;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(info, "info");
        RoleInfo roleInfo = info.getRoleInfo();
        if (roleInfo == null || (((strLIZ2 = roleInfo.LIZ()) == null || strLIZ2.length() == 0 || (strLIZIZ = roleInfo.LIZIZ()) == null || strLIZIZ.length() == 0) && (((strLJ = roleInfo.LJ()) == null || strLJ.length() == 0 || (strLJFF = roleInfo.LJFF()) == null || strLJFF.length() == 0) && ((strLIZLLL = roleInfo.LIZLLL()) == null || strLIZLLL.length() == 0 || (strLIZJ2 = roleInfo.LIZJ()) == null || strLIZJ2.length() == 0)))) {
            roleInfo = null;
        }
        this.LJII = roleInfo;
        C830870Wbq c830870WbqLIZJ = info.LIZJ();
        if (c830870WbqLIZJ == null || (((strLIZJ = c830870WbqLIZJ.LIZJ()) == null || strLIZJ.length() == 0) && ((strLIZ = c830870WbqLIZJ.LIZ()) == null || strLIZ.length() == 0))) {
            c830870WbqLIZJ = null;
        }
        this.LJIIIIZZ = c830870WbqLIZJ;
        this.LJIIJ = LIZ(info.LIZ());
        this.LJIIIZ = LIZIZ(info.LIZ());
        C2361561HPr c2361561HPrLIZ = info.LIZ();
        if (LIZ(c2361561HPrLIZ) == null && LIZIZ(c2361561HPrLIZ) == null) {
            c2361561HPrLIZ = null;
        }
        this.LJIIJJI = c2361561HPrLIZ;
        C961780b1h c961780b1hLIZIZ = info.LIZIZ();
        if (c961780b1hLIZIZ != null) {
            this.LJ = c961780b1hLIZIZ.LIZJ();
            this.LJFF = c961780b1hLIZIZ.LIZ();
            this.LJI = c961780b1hLIZIZ.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseIntervalConfig ");
            sb.append(c961780b1hLIZIZ);
            StringBuilderCache.release(sb);
            if (this.LJ <= 0) {
                this.LJ = 5;
            }
            if (this.LJFF <= 0) {
                this.LJFF = 10;
            }
            if (this.LJI <= 0) {
                this.LJI = 5;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleBattleInfo roleInfo ");
        if (this.LJII != null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(" liveInfo ");
        if (this.LJIIIIZZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(" moneyCount ");
        if (this.LJIIIZ != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb2.append(z3);
        sb2.append(" equipState ");
        if (this.LJIIJ != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        sb2.append(z4);
        sb2.append(" login ");
        RoleInfo roleInfo2 = this.LJII;
        if (roleInfo2 != null) {
            boolIsLogin = roleInfo2.isLogin();
        } else {
            boolIsLogin = null;
        }
        sb2.append(boolIsLogin);
        StringBuilderCache.release(sb2);
        RoleInfo roleInfo3 = this.LJII;
        if (roleInfo3 != null) {
            if (this.LJIIIIZZ == null && this.LJIIJ == null && this.LJIIIZ == null) {
                Disposable disposable = this.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LIZIZ = null;
                Disposable disposable2 = this.LIZLLL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.LIZLLL = null;
                Disposable disposable3 = this.LIZJ;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                this.LIZJ = null;
                this.LIZ.LIZ(C1HQ0.LIZ);
                RoleInfo roleInfo4 = this.LJII;
                if (roleInfo4 != null) {
                    this.LIZ.LIZ(new C2361621HPx(roleInfo4));
                    return;
                }
                return;
            }
            long j5 = 5;
            if (roleInfo3 != null) {
                if (this.LJIIIIZZ == null && this.LJIIJ != null && this.LJIIIZ != null) {
                    Disposable disposable4 = this.LIZLLL;
                    if (disposable4 != null) {
                        disposable4.dispose();
                    }
                    this.LIZLLL = null;
                    Disposable disposable5 = this.LIZJ;
                    if (disposable5 != null) {
                        disposable5.dispose();
                    }
                    this.LIZJ = null;
                    if (Intrinsics.areEqual(this.LIZ.LIZIZ.LIZIZ(), C1HQE.LIZ) && this.LIZIZ != null) {
                        RoleInfo roleInfo5 = this.LJII;
                        if (roleInfo5 != null && (c2361561HPr2 = this.LJIIJJI) != null) {
                            this.LIZ.LIZ(new C2361601HPv(roleInfo5, c2361561HPr2));
                            return;
                        }
                        return;
                    }
                    this.LIZ.LIZ(C1HQ1.LIZ);
                    LIZLLL();
                    int i = this.LJFF;
                    if (i <= 0) {
                        j3 = 10;
                    } else {
                        j3 = i;
                    }
                    int i2 = this.LJI;
                    if (i2 <= 0) {
                        j4 = 5;
                    } else {
                        j4 = i2;
                    }
                    Disposable disposableLJFF = LJFF(j3, j4, new ALambdaS882S0100000_51(this, 54), new ALambdaS882S0100000_51(this, 55));
                    if (disposableLJFF == null) {
                        return;
                    }
                    this.LIZIZ = disposableLJFF;
                    return;
                }
                if (this.LJIIIIZZ != null && this.LJIIJ == null && this.LJIIIZ == null) {
                    Disposable disposable6 = this.LIZIZ;
                    if (disposable6 != null) {
                        disposable6.dispose();
                    }
                    this.LIZIZ = null;
                    Disposable disposable7 = this.LIZLLL;
                    if (disposable7 != null) {
                        disposable7.dispose();
                    }
                    this.LIZLLL = null;
                    Disposable disposable8 = this.LIZJ;
                    if (disposable8 != null) {
                        disposable8.dispose();
                    }
                    this.LIZJ = null;
                    this.LIZ.LIZ(C2361641HPz.LIZ);
                    RoleInfo roleInfo6 = this.LJII;
                    if (roleInfo6 != null && (c830870Wbq3 = this.LJIIIIZZ) != null) {
                        this.LIZ.LIZ(new C2361591HPu(roleInfo6, c830870Wbq3));
                        return;
                    }
                    return;
                }
                if (this.LJIIIIZZ != null && this.LJIIJ != null && this.LJIIIZ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("enterContinueBattleState state:");
                    sb3.append(this.LIZ.LIZIZ.LIZIZ());
                    sb3.append(" continue:");
                    if (this.LIZJ != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    sb3.append(z5);
                    sb3.append(" timer:");
                    if (this.LIZLLL != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sb3.append(z6);
                    StringBuilderCache.release(sb3);
                    Disposable disposable9 = this.LIZIZ;
                    if (disposable9 != null) {
                        disposable9.dispose();
                    }
                    this.LIZIZ = null;
                    if (Intrinsics.areEqual(this.LIZ.LIZIZ.LIZIZ(), C1HQD.LIZ) && (this.LIZJ != null || this.LIZLLL != null)) {
                        RoleInfo roleInfo7 = this.LJII;
                        if (roleInfo7 != null && (c2361561HPr = this.LJIIJJI) != null) {
                            this.LIZ.LIZ(new C2361601HPv(roleInfo7, c2361561HPr));
                            return;
                        }
                        return;
                    }
                    this.LIZ.LIZ(C2361631HPy.LIZ);
                    C830870Wbq c830870Wbq4 = this.LJIIIIZZ;
                    if (c830870Wbq4 == null || c830870Wbq4.LIZIZ() == null || ((c830870Wbq = this.LJIIIIZZ) != null && (numLIZIZ = c830870Wbq.LIZIZ()) != null && numLIZIZ.intValue() == 0)) {
                        LIZLLL();
                        int i3 = this.LJFF;
                        if (i3 <= 0) {
                            j = 10;
                        } else {
                            j = i3;
                        }
                        int i4 = this.LJI;
                        if (i4 <= 0) {
                            j2 = 5;
                        } else {
                            j2 = i4;
                        }
                        Disposable disposableLJFF2 = LJFF(j, j2, new ALambdaS882S0100000_51(this, 49), new ALambdaS882S0100000_51(this, 50));
                        if (disposableLJFF2 == null) {
                            return;
                        }
                        this.LIZJ = disposableLJFF2;
                        return;
                    }
                    RoleInfo roleInfo8 = this.LJII;
                    if (roleInfo8 != null && (c830870Wbq2 = this.LJIIIIZZ) != null) {
                        this.LIZ.LIZ(new C2361591HPu(roleInfo8, c830870Wbq2));
                    }
                    int i5 = this.LJ;
                    if (i5 > 0) {
                        j5 = i5;
                    }
                    Disposable disposableSubscribe = Observable.timer(j5, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS888S0100000_4(new ALambdaS882S0100000_51(this, 53), (Function0<Unit>) 47), 14));
                    if (disposableSubscribe == null) {
                        return;
                    }
                    this.LIZLLL = disposableSubscribe;
                }
            }
        }
    }

    public final Disposable LJFF(final long j, final long j2, final Function0 function0, final Function0 function02) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLoop delay:");
        sb.append(0L);
        sb.append(" durationOne:");
        sb.append(j);
        sb.append(" durationTwo:");
        sb.append(j2);
        StringBuilderCache.release(sb);
        Observable<Long> observableRepeat = Observable.intervalRange(0L, 1 + j + j2, 0L, 1L, TimeUnit.SECONDS).repeat();
        final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.livesdk.gamesticker.hok.HokGameViewController$startLoop$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.Long r6) {
                /*
                    r5 = this;
                    java.lang.Long r6 = (java.lang.Long) r6
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    long r3 = r2
                    long r1 = r6.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 == 0) goto L24
                    long r3 = r4
                    long r0 = r2
                    long r3 = r3 + r0
                    long r1 = r6.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 == 0) goto L24
                    r0 = 0
                L1f:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L24:
                    r0 = 1
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gamesticker.hok.HokGameViewController$startLoop$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        return observableRepeat.filter(new Predicate(function1) { // from class: X.1HPw
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.gamesticker.hok.HokGameViewController$startLoop$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                Long l2 = l;
                C2361571HPs c2361571HPs = this.this$0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startLoop current duration:");
                sb2.append(l2);
                StringBuilderCache.release(sb2);
                c2361571HPs.getClass();
                long j3 = j;
                if (l2 != null && l2.longValue() == j3) {
                    C2361571HPs c2361571HPs2 = this.this$0;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("startLoop current duration:");
                    sb3.append(l2);
                    sb3.append(" execute taskTwo");
                    StringBuilderCache.release(sb3);
                    c2361571HPs2.getClass();
                    function02.invoke();
                } else {
                    long j4 = j2 + j;
                    if (l2 != null && l2.longValue() == j4) {
                        C2361571HPs c2361571HPs3 = this.this$0;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("startLoop current duration:");
                        sb4.append(l2);
                        sb4.append(" execute taskOne");
                        StringBuilderCache.release(sb4);
                        c2361571HPs3.getClass();
                        function0.invoke();
                    }
                }
                return Unit.INSTANCE;
            }
        }, 14));
    }
}
