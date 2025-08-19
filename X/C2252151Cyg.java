package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Cyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252151Cyg implements InterfaceC1508705og {
    public final /* synthetic */ Function1<ChooseMusicDResult, Unit> LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2252151Cyg(Function1<? super ChooseMusicDResult, Unit> function1, Function0<Unit> function0) {
        this.LIZ = function1;
        this.LIZIZ = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1508705og
    public final void LIZ(int i, Intent intent) {
        Serializable serializableExtra;
        if (i == -1) {
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra(ChooseMusicDResult.class.getName());
            } else {
                serializableExtra = null;
            }
            if (serializableExtra instanceof ChooseMusicDResult) {
                Function1<ChooseMusicDResult, Unit> function1 = this.LIZ;
                if (function1 != 0) {
                    function1.invoke(serializableExtra);
                    return;
                }
                return;
            }
            Function0<Unit> function0 = this.LIZIZ;
            if (function0 == null) {
                return;
            }
            function0.invoke();
            return;
        }
        Function0<Unit> function02 = this.LIZIZ;
        if (function02 == null) {
            return;
        }
        function02.invoke();
    }
}
