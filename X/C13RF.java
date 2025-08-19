package X;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13RF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13RF {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public C0IP5 LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mb_refactor", this.LIZ);
        jSONObject.put("video_meta", this.LIZIZ);
        jSONObject.put("video_id", this.LIZJ);
        jSONObject.put("video_duration", this.LIZLLL / 1000);
        jSONObject.put("media_type", this.LJ);
        JSONObject jSONObject2 = new JSONObject();
        C0IP5 c0ip5 = this.LJFF;
        if (c0ip5 != null) {
            jSONObject2.put("dynamic_type", c0ip5.LIZ);
            JSONArray jSONArray = new JSONArray();
            List<C13RE> list = this.LJFF.LIZJ;
            if (list != null) {
                for (C13RE c13re : list) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("real_bitrate", c13re.LIZ);
                    jSONObject3.put("fps", c13re.LIZIZ);
                    jSONObject3.put("definition", c13re.LIZJ);
                    jSONObject3.put("quality", c13re.LIZLLL);
                    jSONObject3.put("quality_type", c13re.LJ);
                    jSONObject3.put("vtype", c13re.LJFF);
                    jSONObject3.put("vwidth", c13re.LJI);
                    jSONObject3.put("vheight", c13re.LJII);
                    jSONObject3.put("bitrate", c13re.LJIIIZ);
                    jSONObject3.put("size", c13re.LJIIJ);
                    jSONObject3.put("additional_tags", c13re.LJIIIIZZ);
                    jSONObject3.put("codec_type", c13re.LJIIJJI);
                    jSONObject3.put("file_hash", c13re.LJIIL);
                    jSONObject3.put("file_id", c13re.LJIILIIL);
                    jSONObject3.put("main_url", c13re.LJIILJJIL);
                    jSONObject3.put("backup_url_1", c13re.LJIILL);
                    jSONObject3.put("backup_url_2", c13re.LJIILLIIL);
                    jSONObject3.put("backup_url_3", c13re.LJIIZILJ);
                    jSONObject3.put("sub_info", c13re.LJIJ);
                    jSONObject3.put("decode_complexity", c13re.LJIJJ);
                    jSONObject3.put("video_extra", c13re.LJIJJLI);
                    jSONArray.put(jSONObject3);
                }
            }
            jSONObject2.put("dynamic_video_list", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            List<C13RE> list2 = this.LJFF.LIZIZ;
            if (list2 != null) {
                for (C13RE c13re2 : list2) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("real_bitrate", c13re2.LIZ);
                    jSONObject4.put("quality", c13re2.LIZLLL);
                    jSONObject4.put("vtype", c13re2.LJFF);
                    jSONObject4.put("bitrate", c13re2.LJIIIZ);
                    jSONObject4.put("size", c13re2.LJIIJ);
                    jSONObject4.put("codec_type", c13re2.LJIIJJI);
                    jSONObject4.put("file_hash", c13re2.LJIIL);
                    jSONObject4.put("file_id", c13re2.LJIILIIL);
                    jSONObject4.put("main_url", c13re2.LJIILJJIL);
                    jSONObject4.put("backup_url_1", c13re2.LJIILL);
                    jSONObject4.put("backup_url_2", c13re2.LJIILLIIL);
                    jSONObject4.put("sub_info", c13re2.LJIJ);
                    jSONObject4.put("decode_complexity", c13re2.LJIJJ);
                    jSONObject4.put("video_extra", c13re2.LJIJJLI);
                    jSONArray2.put(jSONObject4);
                }
            }
            jSONObject2.put("dynamic_audio_list", jSONArray2);
        }
        jSONObject.put("dynamic_video", jSONObject2);
        return new JSONObject().put("video_info", new JSONObject().put("data", jSONObject));
    }
}
