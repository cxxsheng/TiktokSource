package X;

import org.json.JSONArray;

/* renamed from: X.0iwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266190iwg extends C1266070iwU {
    public final String LJII;
    public final String[] LJIIIIZZ;

    @Override // X.C1266070iwU
    public final String toString() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1266190iwg(JSONArray jSONArray) {
        super(21, 35, 0);
        this.LJIIIIZZ = new String[]{"enableXasan", "debug", "maxSimultaneousAlloc", "sampleRate", "monitorAllocSize", "monitorType", "monitorBugType", "soName"};
        if (jSONArray != null && jSONArray.length() < 10) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jSONArray.length(); i++) {
                String[] strArr = this.LJIIIIZZ;
                if (i >= strArr.length) {
                    break;
                }
                sb.append(strArr[i]);
                sb.append("=");
                sb.append(jSONArray.optString(i));
                sb.append("\n");
            }
            this.LJII = sb.toString();
        }
    }
}
