package X;

import android.view.View;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.bottom.event.CheckRootStateEvent;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724470SNe {
    public final C724480SNf LIZ;
    public final C724530SNk LIZIZ;
    public final Function1<? super C724500SNh, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public final void LIZIZ() {
        C724500SNh c724500SNhLIZ;
        if (Intrinsics.areEqual(this.LIZIZ.l, "audio_selected")) {
            return;
        }
        InterfaceC724620SNt interfaceC724620SNt = C724600SNr.LIZ;
        InterfaceC724620SNt interfaceC724620SNt2 = C724600SNr.LIZ;
        if (interfaceC724620SNt2 != null && (c724500SNhLIZ = interfaceC724620SNt2.LIZ("audio_selected")) != null) {
            this.LIZIZ.uV(c724500SNhLIZ, true);
        }
    }

    public final void LIZLLL() {
        C724500SNh c724500SNhLIZIZ;
        Function1<? super C724500SNh, Unit> function1;
        InterfaceC724620SNt interfaceC724620SNt = C724600SNr.LIZ;
        InterfaceC724620SNt interfaceC724620SNt2 = C724600SNr.LIZ;
        if (interfaceC724620SNt2 != null && (c724500SNhLIZIZ = interfaceC724620SNt2.LIZIZ()) != null && (function1 = this.LIZJ) != null) {
            function1.invoke(c724500SNhLIZIZ);
        }
    }

    public final void LIZ() {
        HashMap<String, Object> map = C0SO6.LIZ;
        if (!((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue()) {
            Function0<Unit> function0 = this.LIZLLL;
            if (function0 != null) {
                function0.invoke();
            }
            C724530SNk c724530SNk = this.LIZIZ;
            ArrayList<C724500SNh> funcItemList = this.LIZ.LIZ;
            c724530SNk.getClass();
            Intrinsics.checkNotNullParameter(funcItemList, "funcItemList");
            if (c724530SNk.l != null) {
                c724530SNk.l = null;
                c724530SNk.e = null;
                ArrayList<C724500SNh> arrayListLIZ = C724550SNm.LIZ(funcItemList);
                C724540SNl c724540SNl = c724530SNk.j;
                if (c724540SNl != null) {
                    c724540SNl.setList(arrayListLIZ);
                }
                View view = c724530SNk.k;
                if (view != null) {
                    view.setVisibility(8);
                }
                ((CheckRootStateEvent) C724930SOy.LIZ(c724530SNk).get(CheckRootStateEvent.class)).setCheckRootEvent(true);
            }
        }
    }

    public final void LIZJ(String type) {
        C724500SNh c724500SNhLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(this.LIZIZ.l, type) && (c724500SNhLIZ = this.LIZ.LIZ(type)) != null) {
            this.LIZIZ.uV(c724500SNhLIZ, false);
        }
    }

    public C724470SNe(C724480SNf functionItemTree, C0SO0 functionHandlerRegister, C724530SNk fragment, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(functionItemTree, "functionItemTree");
        Intrinsics.checkNotNullParameter(functionHandlerRegister, "functionHandlerRegister");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = functionItemTree;
        this.LIZIZ = fragment;
        this.LIZJ = function1;
        this.LIZLLL = function0;
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C723210SIi.LIZ().LIZ().getClass();
    }
}
