package X;

import org.json.JSONObject;

/* renamed from: X.12W4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W4 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public JSONObject LJII;
    public Object LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public JSONObject LJIIL;
    public JSONObject LJIILIIL;

    public final String toString() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("\tcategory: ");
        sb.append(this.LIZ);
        sb.append("\t\ttag: ");
        sb.append(this.LIZIZ);
        sb.append("\t\nlabel: ");
        sb.append(this.LIZJ);
        sb.append("\nisAd: ");
        sb.append(this.LIZLLL);
        sb.append("\t\ncid: ");
        sb.append(this.LJ);
        sb.append("\t\ngroupId：");
        sb.append(this.LJFF);
        sb.append("\nlogExtra: ");
        sb.append(this.LJI);
        sb.append("\t\nextValue: 0\nextJson: ");
        sb.append(this.LJII);
        sb.append("\nclickTrackUrl: ");
        String strValueOf2 = "";
        sb.append("");
        sb.append(" \neventSource : 0    \nisV3: ");
        sb.append(this.LJIIJ);
        sb.append("    \nV3EventName: ");
        sb.append(this.LJIIJJI);
        sb.append("    \nV3EventParams: ");
        JSONObject jSONObject = this.LJIIL;
        if (jSONObject == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(jSONObject);
        }
        sb.append(strValueOf);
        sb.append("\nV1EventParams: ");
        JSONObject jSONObject2 = this.LJIILIIL;
        if (jSONObject2 != null) {
            strValueOf2 = String.valueOf(jSONObject2);
        }
        sb.append(strValueOf2);
        return sb.toString();
    }
}
