package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619740OCj implements Observer<KVData> {
    public final Context a;
    public final View b;
    public final C0ALD c;
    public final int d;
    public long e;
    public final DataCenter f;
    public final String g;
    public C619000O9n h;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r4 > 1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
    
        if (r0 > 1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619740OCj.LIZ():void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        View contentView;
        View contentView2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            if (key.length() != 0) {
                String key2 = kVData.getKey();
                int iHashCode = key2.hashCode();
                if (iHashCode != -1357019912) {
                    if (iHashCode != 1060055221 || !key2.equals("data_keyboard_status")) {
                        return;
                    }
                } else if (!key2.equals("data_pre_show_keyboard")) {
                    return;
                }
                Boolean bool = (Boolean) kVData.getData();
                if (bool != null) {
                    if (bool.booleanValue()) {
                        C619000O9n c619000O9n = this.h;
                        if (c619000O9n != null && (contentView2 = c619000O9n.getContentView()) != null) {
                            contentView2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    C619000O9n c619000O9n2 = this.h;
                    if (c619000O9n2 == null || (contentView = c619000O9n2.getContentView()) == null) {
                        return;
                    }
                    contentView.setVisibility(0);
                }
            }
        }
    }

    public C619740OCj(Context context, C05WW view, C0ALD c0ald, int i, long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = view;
        this.c = c0ald;
        this.d = i;
        this.e = j;
        this.f = dataCenter;
        this.g = "BubbleComponent";
        dataCenter.observe("data_pre_show_keyboard", this);
        dataCenter.observe("data_keyboard_status", this);
    }
}
