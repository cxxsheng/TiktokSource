package X;

import android.os.Build;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163380gGr implements C0XDY {
    public boolean LIZ;
    public final /* synthetic */ SearchResultFragment LIZIZ;

    @Override // X.C0XDY
    public final void onHide() {
        NextLiveData<Integer> nextLiveData;
        if (!this.LIZ) {
            return;
        }
        SearchResultFragment searchResultFragment = this.LIZIZ;
        searchResultFragment.getClass();
        C1181120gjT.LIZLLL("search_keyboard", "onKeyboardHide");
        VosComponentImpl vosComponentImpl = searchResultFragment.v1;
        if (vosComponentImpl != null) {
            vosComponentImpl.LJIL(false);
        }
        SearchKeyboardViewModel searchKeyboardViewModelRW = this.LIZIZ.RW();
        if (searchKeyboardViewModelRW != null && (nextLiveData = searchKeyboardViewModelRW.d) != null) {
            nextLiveData.setValue(0);
        }
        this.LIZ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    @Override // X.C0XDY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShow() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1163380gGr.onShow():void");
    }

    public C1163380gGr(SearchResultFragment searchResultFragment) {
        this.LIZIZ = searchResultFragment;
    }

    public static void LIZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", Build.MODEL);
        jSONObject.put("version", Build.VERSION.RELEASE);
        TerminalMonitor.monitorStatusRate("window_insets_compat_height_invalid", i, jSONObject);
    }
}
