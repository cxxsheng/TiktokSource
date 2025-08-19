package com.bytedance.android.livesdk.calendar;

import X.C21305218Jb;
import android.database.Cursor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.calendar.CalendarManager$getCalendars$1$1", f = "CalendarManager.kt", i = {0}, l = {281}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CalendarManager$getCalendars$1$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super C21305218Jb>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Cursor $it;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarManager$getCalendars$1$1(Cursor cursor, Continuation<? super CalendarManager$getCalendars$1$1> continuation) {
        super(2, continuation);
        this.$it = cursor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CalendarManager$getCalendars$1$1 calendarManager$getCalendars$1$1 = new CalendarManager$getCalendars$1$1(this.$it, continuation);
        calendarManager$getCalendars$1$1.L$0 = obj;
        return calendarManager$getCalendars$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super C21305218Jb> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                sequenceScope = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
        }
        while (this.$it.moveToNext()) {
            long j = this.$it.getLong(0);
            String string = this.$it.getString(1);
            String string2 = this.$it.getString(2);
            String string3 = this.$it.getString(3);
            C21305218Jb c21305218Jb = new C21305218Jb(j, string, this.$it.getInt(5), string2, this.$it.getString(4), string3, this.$it.getString(6));
            this.L$0 = sequenceScope;
            this.label = 1;
            if (sequenceScope.yield(c21305218Jb, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
