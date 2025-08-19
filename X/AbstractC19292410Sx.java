package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.10Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19292410Sx<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public String a;
    public final Map<String, String> b = new LinkedHashMap();

    public abstract String LLLLIL();

    public abstract void LLLLJI();

    public abstract void LLLLL();

    public abstract void LLLLLIL(String str, JSONObject jSONObject);

    public abstract void onPause();

    public abstract void onResume();
}
